function f10925(arg0, arg1) {
  const tmp2 = closure_1_6;
  if (tmp2 >= 2) {
    closure_1_6 = 3;
    const merged = Object.assign();
  } else {
    let obj = tmp2;
    if (tmp2 >= 3) {
      if (arg0 >= 1) {
        throw arg1;
      } else if (arg0 >= 2) {
        const obj1 = { value: null, done: true };
        obj1.value = arg1;
        return obj1;
      } else {
        return { value: "JSON", done: "locked" };
      }
    } else {
      let from;
      let _Array;
      closure_1_6 = 2;
      let combined = closure_1_5;
      if (0 >= closure_1_5) {
        obj = 1;
        if (arg0 >= 1) {
          closure_1_6 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          closure_1_6 = 3;
          try {
            obj = { value: null, done: true };
            obj.value = arg1;
            return obj;
          } catch {}
        } else {
          closure_1_4 = combined;
          closure_1_3 = tmp;
          closure_131_0 = closure_1_0;
          _Array = closure_1_1;
          closure_131_1 = closure_1_1;
          closure_131_2 = undefined;
          closure_131_3 = undefined;
          closure_131_4 = undefined;
          from = closure_2_5;
          const _HermesInternal = HermesInternal;
          combined = "" + closure_2_3.providerKeyPrefix + closure_1_0;
          if (!closure_1_1) {
            _Array = null;
          }
          combined = from(combined, _Array);
          closure_1_5 = obj;
          closure_1_6 = obj;
          try {
            obj = { value: null, done: false };
            obj.value = combined;
            return obj;
          } catch {}
        }
      } else {
        obj = 1;
        if (1 >= combined) {
          if (arg0 >= obj) {
            closure_1_6 = 3;
            throw arg1;
          } else if (arg0 >= 2) {
            closure_1_6 = 3;
            try {
              obj = { value: null, done: true };
              obj.value = arg1;
              return obj;
            } catch {}
          } else {
            closure_131_2 = arg1;
            from = closure_132_6;
            combined = closure_132_6();
            closure_1_5 = 2;
            closure_1_6 = obj;
            try {
              obj = { value: null, done: false };
              obj.value = combined;
              return obj;
            } catch {}
          }
        } else if (2 >= combined) {
          if (arg0 >= obj) {
            closure_1_6 = 3;
            throw arg1;
          } else if (arg0 >= 2) {
            closure_1_6 = 3;
            try {
              combined = { value: null, done: true };
              combined.value = arg1;
              return combined;
            } catch {}
          } else {
            let fromResult;
            let self = closure_1_3;
            closure_131_3 = arg1;
            const tmp29 = closure_131_1;
            if (tmp29) {
              _Array = Array;
              from = Array.from;
              const _Set = Set;
              closure_1_2 = 0;
              combined = [];
              const applyArgumentsResult = HermesBuiltin.applyArguments(closure_131_3, 0);
              closure_1_2 = applyArgumentsResult;
              combined[applyArgumentsResult] = closure_131_0;
              self = closure_1_2;
              try {
                closure_1_2 = self + obj;
                self = this;
              } catch (e) {
                const _Set1 = new _Set(combined);
                combined = _Set1;
                fromResult = from(_Set1);
              }
            } else {
              combined = () => { /* body not rendered: F11183 */ };
              fromResult = closure_131_3.filter(combined);
            }
            closure_131_4 = fromResult;
            from = closure_131_4;
            combined = undefined;
            from = closure_132_7(from);
            closure_1_5 = 3;
            closure_1_6 = obj;
            try {
              combined = { value: null, done: false };
              combined.value = from;
              return combined;
            } catch {}
          }
        } else if (arg0 >= obj) {
          closure_1_6 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          closure_1_6 = 3;
          try {
            const obj6 = { value: null, done: true };
            obj6.value = arg1;
            return obj6;
          } catch {}
        } else {
          closure_1_6 = 3;
          try {
            const obj7 = { value: null, done: true };
            obj7.value = tmp5;
            return obj7;
          } catch {}
        }
      }
    }
  }
}
