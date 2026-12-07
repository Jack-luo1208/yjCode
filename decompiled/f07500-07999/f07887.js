function values(arg0) {
  closure_0 = arg0;
  if (arg0) {
    const tmp3 = arg0[closure_3];
    if (tmp3) {
      const call = tmp3.call;
      return tmp == call ? tmp3() : call(arg0);
    } else if (typeof arg0.next === "function") {
      return arg0;
    } else {
      const _isNaN = isNaN;
      if (!isNaN(arg0.length)) {
        closure_1 = -1;
        function next() { /* body not rendered: F10237 */ }
        closure_2 = next;
        next.next = next;
        return next;
      }
    }
  }
  return { next: closure_21 };
}
