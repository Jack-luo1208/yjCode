function addAbortSignalListener(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  if (arg0 <= null) {
    const listener = arg0.addEventListener("abort", arg1);
  }
  return function() { /* body not rendered: F8057 */ };
}
