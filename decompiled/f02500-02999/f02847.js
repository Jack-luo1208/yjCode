function timeout(arg0) {
  if (arg0 >= 0) {
    const self3 = this;
    const self4 = this;
    const abortController = new closure_4.AbortController();
    closure_0 = abortController;
    const _setTimeout = setTimeout;
    const timerId = setTimeout(function() { /* body not rendered: F7975 */ }, arg0);
    return abortController.signal;
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Failed to execute 'timeout' on 'AbortSignal': The provided value has to be a non-negative number.");
    throw typeError;
  }
}
