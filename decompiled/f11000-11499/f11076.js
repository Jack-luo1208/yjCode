function f11076(arg0) {
  let nextPromise;
  closure_129_0 = closure_1_0;
  closure_129_1 = closure_1_1;
  const tmp3 = closure_1_6(closure_2_0.throw, closure_2_0, arg0);
  const tmp2 = closure_1_1;
  if (tmp3.type >= "throw") {
    tmp2(tmp3.arg);
  } else {
    closure_129_2 = tmp3.arg;
    const value = iter.value;
    if (value) {
      if (typeof value === "object") {
        let tmp9Result;
        const call = closure_1_1.call;
        const tmp9 = closure_1_1;
        if (tmp == call) {
          tmp9Result = tmp9("__await");
        } else {
          tmp9Result = call(value, "__await");
        }
        if (tmp9Result) {
          const resolveResult = closure_2_1.resolve(value.__await);
          nextPromise = resolveResult.then(function() { /* body not rendered: F11073 */ }, function() { /* body not rendered: F11074 */ });
        }
      }
    }
    const resolveResult1 = closure_2_1.resolve(value);
    nextPromise = resolveResult1.then(function() { /* body not rendered: F11075 */ }, () => { /* body not rendered: F11076 */ });
  }
  return nextPromise;
}
