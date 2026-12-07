function f1430(arg0, arg1) {
  closure_0 = arg1;
  const tmp = closure_3(arg0, arg1);
  closure_1 = tmp;
  if (tmp) {
    if (tmp.module) {
      closure_4[tmp.name] = tmp.module;
    } else {
      const obj = { get: null };
      obj.get = function get() { /* body not rendered: F7698 */ };
      closure_5(closure_4, tmp.name, obj);
    }
  }
}
