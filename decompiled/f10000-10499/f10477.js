function f10477(arg0) {
  const tmp2 = closure_1_20;
  if (tmp2 >= 2) {
    closure_1_20 = 3;
    const merged = Object.assign();
  } else {
    try {
      if (tmp3 >= 3) {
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
        closure_1_20 = 2;
        const tmp5 = closure_1_19;
        if (0 >= tmp5) {
          if (arg0 >= 1) {
            closure_1_20 = 3;
            throw arg1;
          } else if (arg0 >= 2) {
            closure_1_20 = 3;
            try {
              const obj12 = { value: null, done: true };
              obj12.value = arg1;
              return obj12;
            }
          } else {
            closure_1_14 = tmp;
            closure_1_15 = tmp5;
            closure_143_1 = undefined;
            closure_143_0 = closure_1_0;
            let tmp103 = closure_1_1;
            if (closure_1_1 >= undefined) {
              tmp103 = closure_2_2();
            }
            closure_143_1 = tmp103;
            closure_143_2 = undefined;
            closure_143_3 = undefined;
            closure_143_4 = undefined;
            closure_143_5 = undefined;
            closure_143_6 = undefined;
            closure_143_7 = undefined;
            closure_143_8 = undefined;
            closure_1_19 = 1;
            closure_1_20 = 1;
            try {
              return { value: "params", done: "params" };
            }
          }
        } else {
          try {
            if (1 >= tmp5) {
              if (arg0 >= 1) {
                closure_1_20 = 3;
                throw arg1;
              } else if (arg0 >= 2) {
                closure_1_20 = 3;
                try {
                  const obj13 = { value: null, done: true };
                  obj13.value = arg1;
                  return obj13;
                }
              } else {
                if (typeof closure_143_0.entries !== "function") {
                  if (typeof closure_143_0.getParts === "function") {
                    closure_143_0.entries = function entries() { /* body not rendered: F11117 */ };
                  } else {
                    const _Error2 = Error;
                    const self5 = this;
                    const self6 = this;
                    const error = new Error("Unsupported FormData implementation");
                    throw error;
                  }
                }
                closure_143_2 = closure_143_0.entries();
                closure_143_3 = [];
                closure_1_3 = closure_143_2;
                closure_1_3 = closure_143_2;
                closure_1_2 = closure_143_2[Symbol.iterator]();
                const nextResult = closure_1_2.next();
                closure_1_2 = closure_1_2;
                if (closure_1_2 >= undefined) {
                  const _HermesInternal3 = HermesInternal;
                  closure_143_3.push("--" + closure_143_1 + "--\r\n");
                  closure_143_8 = closure_143_3.map(() => { /* body not rendered: F11118 */ });
                  const obj14 = { body: null, boundary: null };
                  obj14.body = closure_142_3(closure_143_8);
                  obj14.boundary = closure_143_1;
                  closure_1_20 = 3;
                  try {
                    const obj15 = { value: null, done: true };
                    obj15.value = obj14;
                    return obj15;
                  }
                } else {
                  closure_1_17 = 1;
                  closure_1_4 = nextResult;
                  const iter = nextResult[Symbol.iterator]();
                  closure_1_4 = nextResult;
                  closure_1_5 = undefined;
                  let tmp35 = iter === undefined;
                  if (!tmp35) {
                    closure_1_5 = iter.next();
                  }
                  closure_143_4 = closure_1_5;
                  closure_1_5 = undefined;
                  let obj3 = tmp34;
                  if (!tmp35) {
                    tmp35 = tmp40;
                    obj3 = iter2;
                    if (iter !== undefined) {
                      closure_1_5 = iter.next();
                      tmp35 = tmp40;
                      obj3 = iter2;
                    }
                  }
                  closure_143_5 = closure_1_5;
                  if (!tmp35) {
                    obj3.return();
                  }
                  const _HermesInternal = HermesInternal;
                  closure_143_3.push("--" + closure_143_1 + "\r\n");
                  const _Object = Object;
                  const entries = Object.entries(closure_142_1(closure_143_5, closure_143_4));
                  closure_1_7 = entries;
                  closure_1_7 = entries;
                  closure_1_6 = entries[Symbol.iterator]();
                  const nextResult1 = closure_1_6.next();
                  closure_1_6 = closure_1_6;
                  while (closure_1_6 < undefined) {
                    closure_1_17 = 2;
                    closure_1_8 = nextResult1;
                    let tmp114 = nextResult1;
                    let iter3 = nextResult1[Symbol.iterator]();
                    closure_1_8 = nextResult1;
                    closure_1_9 = undefined;
                    let tmp115 = iter3;
                    let iter4 = iter3;
                    let tmp61 = iter3 === undefined;
                    if (!tmp61) {
                      closure_1_9 = iter3.next();
                    }
                    let tmp56 = closure_1_15;
                    let tmp57 = closure_1_9;
                    closure_143_6 = closure_1_9;
                    closure_1_9 = undefined;
                    let obj4 = tmp115;
                    if (!tmp61) {
                      let tmp58 = closure_1_8;
                      let tmp59 = tmp115;
                      let tmp60 = iter4 === undefined;
                      tmp61 = tmp60;
                      obj4 = iter4;
                      if (!tmp60) {
                        closure_1_9 = iter4.next();
                        tmp61 = tmp60;
                        obj4 = iter4;
                      }
                    }
                    let tmp62 = closure_1_15;
                    let tmp63 = closure_1_9;
                    closure_143_7 = closure_1_9;
                    if (!tmp61) {
                      obj4.return();
                    }
                    let tmp64 = closure_1_15;
                    let tmp65 = closure_143_7;
                    if (tmp65) {
                      let tmp66 = closure_143_3;
                      let tmp67 = closure_143_6;
                      let tmp68 = closure_143_7;
                      let _HermesInternal2 = HermesInternal;
                      let str9 = "";
                      let str10 = ": ";
                      let str11 = "\r\n";
                      let arr2 = closure_143_3.push("" + closure_143_6 + ": " + closure_143_7 + "\r\n");
                    }
                    closure_1_17 = 1;
                    continue;
                  }
                  closure_143_3.push("\r\n");
                  if (typeof closure_143_5 === "string") {
                    closure_143_3.push(closure_143_5);
                  } else {
                    const _Blob = Blob;
                    if (closure_143_5 instanceof Blob) {
                      closure_1_16 = closure_143_3;
                      closure_1_13 = closure_143_3.push;
                      const _Uint8Array = Uint8Array;
                      closure_1_12 = Uint8Array;
                      closure_1_19 = 4;
                      closure_1_20 = 1;
                      try {
                        const obj16 = { value: null, done: false };
                        obj16.value = tmp85;
                        return obj16;
                      }
                    } else {
                      if (typeof closure_143_5 === "object") {
                        if ("bytes" in closure_143_5) {
                          closure_1_11 = closure_143_3;
                          closure_1_10 = closure_143_3.push;
                          closure_1_19 = 5;
                          closure_1_20 = 1;
                          try {
                            const obj17 = { value: null, done: false };
                            obj17.value = tmp80;
                            return obj17;
                          }
                        }
                      }
                      const _Error = Error;
                      const self3 = this;
                      const self4 = this;
                      const error1 = new Error("Unsupported FormDataPart implementation");
                      throw error1;
                    }
                  }
                }
              }
            } else if (2 >= tmp5) {
              closure_1_17 = 0;
              closure_1_2.return();
              throw closure_1_18;
            } else if (3 >= tmp5) {
              closure_1_17 = 1;
              closure_1_6.return();
              throw closure_1_18;
            } else if (4 >= tmp5) {
              if (arg0 >= 1) {
                closure_1_20 = 3;
                throw arg1;
              } else if (arg0 >= 2) {
                closure_1_17 = 0;
                closure_1_2.return();
                closure_1_20 = 3;
              } else {
                const self = this;
                const self2 = this;
                const tmp13 = new closure_1_12(arg1);
                closure_1_13(tmp13);
              }
            } else if (arg0 >= 1) {
              closure_1_20 = 3;
              throw arg1;
            } else if (arg0 >= 2) {
              closure_1_17 = 0;
              closure_1_2.return();
              closure_1_20 = 3;
              try {
                const obj = { value: null, done: true };
                obj.value = arg1;
                return obj;
              }
            } else {
              closure_1_10(arg1);
            }
            closure_143_3.push("\r\n");
            closure_1_17 = 0;
          }
        }
      }
    } catch (e) {
      const obj18 = { value: null, done: true };
      obj18.value = arg1;
      return obj18;
    }
  }
}
