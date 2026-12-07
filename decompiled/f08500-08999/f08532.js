function f8532() {
  const diff = closure_1_0.retainCount - 1;
  closure_1_0.retainCount = diff;
  if (diff <= 0) {
    const resolved = Promise.resolve();
    const nextPromise = resolved.then(() => { /* body not rendered: F10457 */ });
    nextPromise.catch(() => { /* body not rendered: F10458 */ });
  }
}
