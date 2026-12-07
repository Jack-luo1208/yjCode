function f9563(arg0) {
  closure_0 = arg0;
  const deferred = closure_1.deferred;
  let inTransition;
  if (deferred != null) {
    inTransition = deferred.inTransition;
  }
  if (inTransition) {
    function dispatchResume() { /* body not rendered: F10819 */ }
    const obj2 = closure_1_3();
    obj2.startTransition(dispatchResume);
  } else {
    const obj = { type: "RESUME", failed: null };
    obj.failed = arg0;
    closure_2(obj);
  }
}
