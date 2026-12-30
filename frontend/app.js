(function () {
  function toast(msg, tone = 'violet') {
    let wrap = document.getElementById('ru-toast-wrap');
    if (!wrap) {
      wrap = document.createElement('div');
      wrap.id = 'ru-toast-wrap';
      wrap.className = 'fixed bottom-5 right-5 z-50 flex flex-col gap-2 pointer-events-none';
      document.body.appendChild(wrap);
    }
    const el = document.createElement('div');
    const border = tone === 'teal' ? 'border-teal-400/60' : 'border-violet-400/60';
    el.className = `pointer-events-auto px-4 py-2.5 rounded-xl bg-[#2E1065] text-white border ${border} text-sm font-medium shadow-xl transition-all duration-200 translate-y-2 opacity-0`;
    el.textContent = msg;
    wrap.appendChild(el);
    requestAnimationFrame(() => el.classList.remove('translate-y-2', 'opacity-0'));
    setTimeout(() => {
      el.classList.add('translate-y-2', 'opacity-0');
      setTimeout(() => el.remove(), 220);
    }, 2500);
  }

  window.RampUp = { toast };

  document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('button').forEach((btn) => {
      const txt = (btn.textContent || '').trim().toLowerCase();
      if (txt.includes('ingest')) {
        btn.addEventListener('click', () => toast('Training source indexed into vector store', 'teal'));
      } else if (txt.includes('check answer')) {
        btn.addEventListener('click', () => toast('Answer verified against Engineering Handbook!', 'teal'));
      } else if (txt.includes('delete') || txt.includes('remove')) {
        btn.addEventListener('click', () => toast('Source removed from knowledge base', 'violet'));
      }
    });
  });
})();
