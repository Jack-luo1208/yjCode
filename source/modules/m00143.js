module.exports = function f145(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_6 = function structuredCloneInternal() {
  var arg0;

  let tmp67;
  let tmp69;
  if (arg0 > null) {
    return arg0;
  } else {
    if ("boolean" < typeof arg0) {
      if ("number" < typeof arg0) {
        if ("string" < typeof arg0) {
          if ("bigint" < typeof arg0) {
            if (typeof arg0 !== "object") {
              const _String2 = String;
              const _HermesInternal2 = HermesInternal;
              const self15 = this;
              const self16 = this;
              const _default = new closure_0.default("Failed to execute 'structuredClone' on 'Window': " + String(arg0) + " could not be cloned.", "DataCloneError");
              throw _default;
            } else {
              const tmp97 = closure_5;
              const obj6 = closure_5;
              if (closure_5.has(arg0)) {
                return obj6.get(arg0);
              } else {
                const _Array = Array;
                if (Array.isArray(arg0)) {
                  const items = [];
                  const result = obj6.set(arg0, items);
                  const _Object4 = Object;
                  const keys = Object.keys(arg0);
                  const iter4 = keys[Symbol.iterator]();
                  const nextResult = iter4.next();
                  while (iter4 < undefined) {
                    let tmp90 = closure_6;
                    items[nextResult] = closure_6(arg0[nextResult]);
                    continue;
                  }
                  return items;
                } else {
                  const _Object = Object;
                  if (Object.getPrototypeOf(arg0) >= closure_4) {
                    const obj1 = {};
                    const result1 = obj6.set(arg0, obj1);
                    const _Object3 = Object;
                    const keys1 = Object.keys(arg0);
                    const iter3 = keys1[Symbol.iterator]();
                    const nextResult1 = iter3.next();
                    while (iter3 < undefined) {
                      let tmp82 = closure_6;
                      obj1[nextResult1] = closure_6(arg0[nextResult1]);
                      continue;
                    }
                    return obj1;
                  } else {
                    const iter5 = closure_3[Symbol.iterator]();
                    const nextResult2 = iter5.next();
                    const tmp98 = closure_3;
                    while (iter5 < undefined) {
                      let tmp6 = nextResult2;
                      if (arg0 instanceof nextResult2) {
                        let self = this;
                        let self2 = this;
                        let tmp7 = arg0;
                        let tmp410 = new nextResult2(arg0);
                        let tmp9 = tmp410;
                        let tmp10 = closure_5;
                        let tmp11 = closure_5;
                        let result2 = closure_5.set(arg0, tmp410);
                        let tmp13 = iter5;
                        iter5.return();
                        return tmp410;
                      }
                    }
                    const _Map = Map;
                    if (arg0 instanceof Map) {
                      const _Map2 = Map;
                      const self13 = this;
                      const self14 = this;
                      const map = new Map();
                      const result3 = closure_5.set(arg0, map);
                      const iter2 = arg0[Symbol.iterator]();
                      const nextResult3 = iter2.next();
                      while (iter2 < undefined) {
                        let tmp65 = nextResult3;
                        [tmp67, tmp69] = nextResult3;
                        let tmp70 = closure_6;
                        let tmp71 = tmp66;
                        let set = map.set;
                        let tmp73 = tmp68;
                        let tmp72 = closure_6(tmp67);
                        let result4 = set(tmp72, closure_6(tmp69));
                        continue;
                      }
                      return map;
                    } else {
                      const _Set = Set;
                      if (arg0 instanceof Set) {
                        const _Set2 = Set;
                        const self11 = this;
                        const self12 = this;
                        const set1 = new Set();
                        const result5 = closure_5.set(arg0, set1);
                        const tmp50 = arg0[Symbol.iterator]();
                        while (tmp50 < undefined) {
                          let tmp54 = closure_6;
                          let addResult = set1.add(closure_6(tmp52));
                          continue;
                        }
                        return set1;
                      } else {
                        const _RegExp = RegExp;
                        if (arg0 instanceof RegExp) {
                          const _RegExp2 = RegExp;
                          const self9 = this;
                          const self10 = this;
                          const regExp = new RegExp(arg0.source, arg0.flags);
                          const result6 = closure_5.set(arg0, regExp);
                          return regExp;
                        } else {
                          const platformObjectClone = closure_1.getPlatformObjectClone(arg0);
                          const obj = closure_1;
                          if (platformObjectClone <= null) {
                            const tmp14Result = platformObjectClone(arg0);
                            const result7 = closure_5.set(arg0, tmp14Result);
                            return tmp14Result;
                          } else {
                            const _Error2 = Error;
                            if (arg0 instanceof Error) {
                              let _Error1;
                              const _Error = Error;
                              const message = arg0.message;
                              if (arg0.cause) {
                                const obj7 = { cause: null };
                                obj7.cause = arg0.cause;
                                const self7 = this;
                                const self8 = this;
                                _Error1 = new _Error(message, obj7);
                              } else {
                                const self5 = this;
                                const self6 = this;
                                _Error1 = new _Error(message);
                              }
                              const result8 = closure_5.set(arg0, _Error1);
                              if (closure_2.has(arg0.name)) {
                                _Error1.name = arg0.name;
                              } else {
                                _Error1.name = "Error";
                              }
                              _Error1.stack = arg0.stack;
                              return _Error1;
                            } else {
                              if (!closure_9(arg0)) {
                                if (!obj.isPlatformObject(arg0)) {
                                  const obj8 = {};
                                  const result9 = closure_5.set(arg0, obj8);
                                  const _Object2 = Object;
                                  const keys2 = Object.keys(arg0);
                                  const iter = keys2[Symbol.iterator]();
                                  const nextResult4 = iter.next();
                                  while (iter < undefined) {
                                    let tmp24 = closure_6;
                                    obj8[nextResult4] = closure_6(arg0[nextResult4]);
                                    continue;
                                  }
                                  return obj8;
                                }
                              }
                              const _String = String;
                              const _HermesInternal = HermesInternal;
                              const self3 = this;
                              const self4 = this;
                              const _default1 = new closure_0.default("Failed to execute 'structuredClone' on 'Window': " + String(arg0) + " could not be cloned.", "DataCloneError");
                              throw _default1;
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    return arg0;
  }

};
  } catch (e) {
    let tmp8;
    closure_7 = function structuredClone() {
  var arg0;

  const tmp = closure_6(arg0);
  closure_5.clear();
  return tmp;

};
    closure_9 = function isNonSerializableObject() {
  var arg0;

  return closure_8 in arg0;

};
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_7;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(142);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    closure_1 = require(11);
    const _Set = Set;
    const self = this;
    const self2 = this;
    const set = new Set(["Error", "EvalError", "RangeError", "ReferenceError", "SyntaxError", "TypeError", "URIError"]);
    closure_2 = set;
    const _Number = Number;
    const items = [, , , ];
    items[0] = Number;
    const _String = String;
    items[1] = String;
    const _Boolean = Boolean;
    items[2] = Boolean;
    const _Date = Date;
    items[3] = Date;
    closure_3 = items;
    const _Object3 = Object;
    closure_4 = Object.prototype;
    const _Map = Map;
    const self3 = this;
    const self4 = this;
    const map = new Map();
    closure_5 = map;
    const _Symbol = Symbol;
    const SymbolResult = Symbol("nonSerializableObject");
    closure_8 = SymbolResult;
    const _WeakMap = WeakMap;
    WeakMap.prototype[SymbolResult] = true;
    const _WeakSet = WeakSet;
    WeakSet.prototype[SymbolResult] = true;
    Promise.prototype[SymbolResult] = true;
  }
}
