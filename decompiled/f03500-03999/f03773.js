function addListenersToPropsValue(arg0, arg1) {
  if (arg0 instanceof closure_1_1.default) {
    const obj = { propValue: null, listenerId: null };
    obj.propValue = arg0;
    obj.listenerId = arg0.addListener(function() { /* body not rendered: F8202 */ });
    arg1.push(obj);
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      const tmp5 = arg0[Symbol.iterator]();
      while (tmp5 < undefined) {
        let tmp9 = closure_1_12;
        let tmp10 = closure_1_12(tmp7, arg1);
        continue;
      }
    } else {
      const _Object = Object;
      if (arg0 instanceof Object) {
        closure_1_13(arg0, arg1);
      }
    }
  }
}
