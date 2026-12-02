// [13주차 제공] 동시 신청 실험 : 요청을 한꺼번에 만들어 두고 Promise.all 로 "같은 순간" 보낸다
// - 요청마다 Basic 인증 (7주차 Postman 과 같은 방식) → 서버에서는 회원마다 다른 요청
// - credentials: 'omit' : 이 화면의 로그인 쿠키는 보내지 않는다 (아이디는 Authorization 으로만)
(function () {
    const form = document.getElementById('rush-form');
    const btn = document.getElementById('rush-btn');
    const tbody = document.querySelector('#result tbody');
    const $ = (id) => document.getElementById(id);

    function enroll(no, username, postIds) {
        const start = performance.now();
        return fetch('/api/enrollments?postIds=' + encodeURIComponent(postIds), {
            method: 'POST',
            credentials: 'omit',
            headers: { 'Authorization': 'Basic ' + btoa(username + ':1234') }
        }).then(async (res) => {
            let body = {};
            try { body = await res.json(); } catch (e) { /* JSON 이 아닌 응답 */ }
            return { no, username, postIds, status: res.status, text: body.message || body.error || res.statusText, ms: performance.now() - start };
        }).catch((e) => ({ no, username, postIds, status: 0, text: '연결 실패 : ' + e.message, ms: performance.now() - start }));
    }

    function badge(status) {
        const cls = status === 200 ? 'bg-success' : status === 409 ? 'bg-primary' : 'bg-danger';
        return '<span class="badge ' + cls + '">' + (status || '실패') + '</span>';
    }

    function addRow(r, order) {
        const tr = document.createElement('tr');
        tr.dataset.status = r.status;
        tr.innerHTML = '<td>' + order + '</td><td>' + r.no + '</td><td>' + r.username + '</td><td>' + r.postIds + '</td><td>' + badge(r.status) +
            '</td><td>' + (r.status >= 500 ? '서버 오류 — 터미널 로그 확인' : r.text) + '</td><td class="text-end">' + Math.round(r.ms) + '</td>';
        tbody.appendChild(tr);
    }

    form.addEventListener('submit', async function (e) {
        e.preventDefault();
        const postIds = $('postIds').value.replace(/\s/g, '');
        const n = Math.min(Math.max(parseInt($('count').value, 10) || 1, 1), 30);
        const mode = document.querySelector('input[name=mode]:checked').value;
        const reverse = $('reverse').checked;

        btn.disabled = true;
        tbody.innerHTML = '';
        $('result').hidden = false; $('summary').hidden = false; $('next').hidden = false;
        const count = { 200: 0, 409: 0, 500: 0 };
        ['200', '409', '500'].forEach((k) => { $('s-' + k).textContent = '0'; });
        $('s-time').textContent = '…';
        let arrived = 0;
        const t0 = performance.now();

        // ① 요청 n 개를 먼저 모두 만든다 (fetch 는 부르는 즉시 출발한다)
        const jobs = [];
        for (let i = 1; i <= n; i++) {
            const username = mode === 'one' ? 'user01' : 'user' + String(i).padStart(2, '0');
            const ids = (reverse && i % 2 === 0) ? postIds.split(',').reverse().join(',') : postIds;
            jobs.push(enroll(i, username, ids).then((r) => {
                addRow(r, ++arrived); // 도착한 순서대로 표에 쌓는다
                const key = r.status === 200 ? 200 : r.status === 409 ? 409 : 500;
                count[key]++;
                $('s-' + key).textContent = count[key];
                return r;
            }));
        }
        // ② 모두 끝날 때까지 기다린다
        const results = await Promise.all(jobs);
        $('s-time').textContent = Math.round(performance.now() - t0) + 'ms';
        console.log('[동시 신청] 결과', results);
        btn.disabled = false;
    });
})();
