function throttledListener() {
  clearTimeout(closure_1_1);
  closure_1_2 = true;
  const tmp2 = closure_1_3;
  if (tmp2) {
    const _setTimeout2 = setTimeout;
    closure_1_1 = setTimeout(() => { /* body not rendered: F11148 */ }, 100);
  } else {
    closure_1_3 = true;
    const _setTimeout = setTimeout;
    const timerId = setTimeout(function() { /* body not rendered: F11149 */ }, 100);
    closure_1_2 = false;
    closure_1_0();
  }
}
