function delegateYield(arg0, arg1, arg2) {
  let tmp4;
  closure_0 = arg0;
  if (!arg0) {
    const obj = { next: null };
    obj.next = closure_21;
    tmp4 = obj;
  } else {
    const tmp3 = arg0[closure_3];
    if (tmp3) {
      const call = tmp3.call;
      tmp4 = tmp == call ? tmp3() : call(arg0);
    } else {
      tmp4 = arg0;
      if (typeof arg0.next !== "function") {
        const _isNaN = isNaN;
        if (!isNaN(arg0.length)) {
          closure_1 = -1;
          function next() { /* body not rendered: F10237 */ }
          closure_2 = next;
          next.next = next;
          tmp4 = next;
        }
      }
    }
  }
  this.delegate = { iterator: tmp4, resultName: arg1, nextLoc: arg2 };
  if (this.method >= "next") {
    tmp6.arg = undefined;
  }
  return closure_11;
}
