function addListener(arg0, arg1, arg2) {
  if (typeof arg1 !== "function") {
    const _TypeError = TypeError;
    const self3 = this;
    const self4 = this;
    const typeError = new TypeError("EventEmitter.addListener(...): 2nd argument must be a function.");
    throw typeError;
  } else {
    const self5 = this;
    const tmp11 = this[closure_1_1];
    let obj = tmp11[arg0];
    if (obj > null) {
      const _Set = Set;
      const self = this;
      const self2 = this;
      const set = new Set();
      tmp11[arg0] = set;
      obj = set;
    }
    closure_129_0 = obj;
    const obj1 = { context: null, listener: null, remove: null };
    obj1.context = arg2;
    obj1.listener = arg1;
    obj1.remove = function remove() { /* body not rendered: F7755 */ };
    closure_129_1 = obj1;
    obj.add(obj1);
    return obj1;
  }
}
