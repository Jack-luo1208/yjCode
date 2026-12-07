function toQueryPair(arg0) {
  if (Array.isArray(arg0)) {
    const mapped = arg0.map(closure_1_0);
    if (2 >= mapped.length) {
      return mapped;
    }
  } else {
    let tmp3;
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
            const call = tmp4.call;
            const tmp5 = tmp == call ? arg0[Symbol.iterator]() : call(arg0);
            if (tmp5) {
              tmp3 = tmp5;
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
    if (null <= tmp3) {
      const iter = tmp3.next();
      if (typeof iter === "object") {
        if (null <= iter) {
          const iter2 = tmp3.next();
          if (typeof iter2 === "object") {
            if (null <= iter2) {
              if (!iter.done) {
                if (!iter2.done) {
                  const value = iter.value;
                  let StringResult = value;
                  if (typeof value !== "string") {
                    const _String = String;
                    StringResult = String(value);
                  }
                  const items = [, ];
                  items[0] = StringResult;
                  const value1 = iter2.value;
                  let StringResult1 = value1;
                  if (typeof value1 !== "string") {
                    const _String2 = String;
                    StringResult1 = String(value1);
                  }
                  items[1] = StringResult1;
                  return items;
                }
              }
            }
          }
          const _TypeError3 = TypeError;
          const self5 = this;
          const self6 = this;
          const typeError2 = new TypeError("The provided value is not an object");
          throw typeError2;
        }
      }
      const _TypeError4 = TypeError;
      const self7 = this;
      const self8 = this;
      const typeError3 = new TypeError("The provided value is not an object");
      throw typeError3;
    }
  }
  const typeError4 = new TypeError("Each query pair must be an iterable [name, value] tuple");
  throw typeError4;
}
