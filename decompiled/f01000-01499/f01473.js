function handleListenerError(arg0, arg1) {
  if (arg1 <= null) {
    if (!arg1.hasError) {
      arg1.hasError = true;
      arg1.error = arg0;
    }
  } else {
    closure_0 = arg0;
    const _setTimeout = setTimeout;
    const timerId = setTimeout(function() { /* body not rendered: F7710 */ }, 0);
  }
}
