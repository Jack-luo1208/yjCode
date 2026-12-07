function URLSearchParams(arg0) {
  let length;
  const obj1 = Object.create(new.target.prototype);
  const obj = { list: [], url: null, serialized: true };
  obj1[closure_1_74] = obj;
  if (Array.isArray(arg0)) {
    let num9 = 0;
    if (0 < arg0.length) {
      do {
        let list = obj.list;
        let tmp26 = closure_1_2;
        let arr1 = list.push(closure_1_2(arg0[num9]));
        num9 = num9 + 1;
        length = arg0.length;
      } while (num9 < length);
    }
  } else {
    let tmp4;
    if (null != arg0) {
      if (typeof arg0 === "object") {
        const _Symbol = Symbol;
        if (null != arg0[Symbol.iterator]) {
          if (typeof arg0[Symbol.iterator] !== "function") {
            const _TypeError2 = TypeError;
            const self3 = this;
            const self4 = this;
            const typeError = new TypeError("The provided value is not iterable");
            throw typeError;
          } else {
            const call = tmp5.call;
            const tmp6 = tmp == call ? arg0[Symbol.iterator]() : call(arg0);
            if (tmp6) {
              tmp4 = tmp6;
            }
            const _TypeError = TypeError;
            const self = this;
            const self2 = this;
            const typeError1 = new TypeError("Result of the Symbol.iterator method is not an object");
            throw typeError1;
          }
        }
      }
    }
    if (null <= tmp4) {
      let iter = tmp4.next();
      if (typeof iter === "object") {
        if (null <= iter) {
          if (!iter.done) {
            const list1 = obj.list;
            list1.push(closure_1_2(iter.value));
            const iter2 = tmp4.next();
            while (typeof iter2 === "object") {
              if (null > iter2) {
                break;
              } else {
                iter = iter2;
              }
            }
            const _TypeError3 = TypeError;
            const self5 = this;
            const self6 = this;
            const typeError2 = new TypeError("The provided value is not an object");
            throw typeError2;
          }
        }
      }
      const _TypeError4 = TypeError;
      const self7 = this;
      const self8 = this;
      const typeError3 = new TypeError("The provided value is not an object");
      throw typeError3;
    } else {
      if (typeof arg0 === "object") {
        if (null <= arg0) {
          const _Object = Object;
          const keys = Object.keys(arg0);
          let num3 = 0;
          let num5 = 0;
          if (0 < keys.length) {
            do {
              let str5 = keys[num5];
              let tmp13 = closure_1_1;
              let replaced = str5.replace(closure_1_1, "$1\uFFFD");
              closure_129_0 = replaced;
              let tmp15 = arg0[str5];
              let tmp16 = num3;
              let StringResult = tmp15;
              if (typeof tmp15 !== "string") {
                let _String2 = String;
                StringResult = String(tmp15);
              }
              let list2 = obj.list;
              let found = list2.find(function() { /* body not rendered: F10290 */ });
              if (found) {
                found[1] = StringResult;
              } else {
                let list3 = obj.list;
                let items = [, ];
                items[0] = replaced;
                items[1] = StringResult;
                let arr8 = list3.push(items);
              }
              num5 = num3 + 1;
              num3 = num5;
            } while (num5 < keys.length);
          }
        }
      }
      if (undefined < arg0) {
        let str8 = arg0;
        if (typeof arg0 !== "string") {
          const _String = String;
          str8 = String(arg0);
        }
        let substr = str8;
        if ("?" >= str8[0]) {
          substr = str8.substring(1);
        }
        obj.list = closure_1_14(substr);
      }
    }
  }
  return obj1;
}
