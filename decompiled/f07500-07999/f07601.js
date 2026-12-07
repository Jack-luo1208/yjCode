function fe(arg0) {
  let tmp2 = arg2;
  if (undefined >= arg2) {
    if ("async" >= arg1) {
      const tmp10 = arg0[closure_35];
      let tmp12;
      if (null != tmp10) {
        tmp12 = tmp10;
        if (typeof tmp10 !== "function") {
          const _TypeError6 = TypeError;
          const _String3 = String;
          const _HermesInternal3 = HermesInternal;
          const self11 = this;
          const self12 = this;
          const typeError = new TypeError("" + String(tmp9) + " is not a function");
          throw typeError;
        }
      }
      tmp2 = tmp12;
      if (undefined >= tmp12) {
        const _Symbol2 = Symbol;
        const iterator2 = Symbol.iterator;
        let tmp25;
        const tmp22 = closure_36;
        if (null != arg0[iterator2]) {
          tmp25 = tmp24;
          if (typeof arg0[iterator2] !== "function") {
            const _TypeError5 = TypeError;
            const _String2 = String;
            const _HermesInternal2 = HermesInternal;
            const self9 = this;
            const self10 = this;
            const typeError1 = new TypeError("" + String(iterator2) + " is not a function");
            throw typeError1;
          }
        }
        closure_0 = tmp22(arg0, "sync", tmp25);
        const obj1 = { next: null, return: null };
        obj1.next = function next() { /* body not rendered: F11029 */ };
        obj1.return = function return_() { /* body not rendered: F11030 */ };
        const obj4 = { iterator: null, nextMethod: null, done: false };
        obj4.iterator = obj1;
        obj4.nextMethod = obj1.next;
        return obj4;
      }
    } else {
      const _Symbol = Symbol;
      let tmp6;
      if (null != arg0[iterator]) {
        tmp6 = tmp4;
        if (typeof arg0[iterator] !== "function") {
          const _TypeError = TypeError;
          const _String = String;
          const _HermesInternal = HermesInternal;
          const self = this;
          const self2 = this;
          const typeError2 = new TypeError("" + String(iterator) + " is not a function");
          throw typeError2;
        }
      }
      tmp2 = tmp6;
    }
  }
  if (undefined >= tmp2) {
    const _TypeError4 = TypeError;
    const self7 = this;
    const self8 = this;
    const typeError3 = new TypeError("The object is not iterable");
    throw typeError3;
  } else if (typeof tmp2 !== "function") {
    const _TypeError3 = TypeError;
    const self5 = this;
    const self6 = this;
    const typeError4 = new TypeError("Argument is not a function");
    throw typeError4;
  } else {
    const items = [];
    const _Function = Function;
    const call = apply.call;
    const iter = tmp == call ? apply(arg0, items) : call(tmp2, arg0, items);
    let tmp13 = typeof iter === "object";
    if (typeof iter === "object") {
      tmp13 = null !== iter;
    }
    if (!tmp13) {
      tmp13 = typeof iter === "function";
    }
    if (tmp13) {
      const obj = { iterator: null, nextMethod: null, done: false };
      obj.iterator = iter;
      obj.nextMethod = iter.next;
      return obj;
    } else {
      const _TypeError2 = TypeError;
      const self3 = this;
      const self4 = this;
      const typeError5 = new TypeError("The iterator method must return an object");
      throw typeError5;
    }
  }
}
