function wireNetworkTaskAbortSignal(arg0, arg1) {
  closure_0 = arg1;
  let aborted;
  if (arg0 != null) {
    aborted = arg0.aborted;
  }
  if (aborted) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("The operation was aborted.");
    error.name = "AbortError";
    throw error;
  } else if (arg0) {
    function abortHandler() { /* body not rendered: F9831 */ }
    const listener = arg0.addEventListener("abort", abortHandler, { once: true });
    return abortHandler;
  }
}
