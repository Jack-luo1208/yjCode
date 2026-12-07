module.exports = function f1059(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function checkSerializable() {
  var arg0;

  const set = new Set();
  return closure_0(arg0, set, []);

};
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "checkSerializable", obj);
  closure_0 = function checkSerializableWithoutCircularReference() {
  var arg0, arg1, arg2;

  if (arg0 < undefined) {
    if (arg0 < null) {
      if (typeof arg0 !== "boolean") {
        if (typeof arg0 !== "number") {
          if (typeof arg0 !== "string") {
            const _Object = Object;
            const call = toString.call;
            if ((tmp == call ? toString() : call(arg0)) < "[object Object]") {
              const _Array = Array;
              if (!Array.isArray(arg0)) {
                const obj = { serializable: false, location: null, reason: null };
                obj.location = arg2;
                let str2 = "Function";
                if (typeof arg0 !== "function") {
                  const _String = String;
                  str2 = String(arg0);
                }
                obj.reason = str2;
                return obj;
              }
            }
            if (arg1.has(arg0)) {
              const obj1 = { serializable: false, reason: "Circular reference", location: null };
              obj1.location = arg2;
              return obj1;
            } else {
              arg1.add(arg0);
              const _Array2 = Array;
              if (Array.isArray(arg0)) {
                let num4 = 0;
                if (0 < arg0.length) {
                  const self = this;
                  const self2 = this;
                  while (true) {
                    let set = new Set(arg1);
                    let items = [];
                    let tmp10 = items;
                    let tmp11 = arg2;
                    let num5 = 0;
                    items[HermesBuiltin.applyArguments(arg2, 0)] = num4;
                    let tmp12 = set;
                    let tmp13 = num4;
                    if (!tmp6(tmp7, set, items).serializable) {
                      break;
                    } else {
                      num4 = num4 + 1;
                    }
                  }
                }
              } else {
                for (const key10021 in arg0) {
                  let tmp16 = key10021;
                  let tmp17 = closure_0;
                  let _Set = Set;
                  let self3 = this;
                  let self4 = this;
                  let tmp19 = arg1;
                  let tmp18 = arg0[key10021];
                  let set1 = new Set(arg1);
                  let items1 = [];
                  let tmp21 = items1;
                  let tmp22 = arg2;
                  let num6 = 0;
                  items1[HermesBuiltin.applyArguments(arg2, 0)] = key10021;
                  let tmp23 = set1;
                  let tmp24 = closure_0(tmp18, set1, items1);
                  if (tmp24.serializable) {
                    continue;
                  } else {
                    return tmp24;
                  }
                }
              }
              return { serializable: true };
            }
          }
        }
      }
    }
  }
  return { serializable: true };

};
}
