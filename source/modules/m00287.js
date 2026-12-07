module.exports = function f289(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const _module = require(286);
  ({ VOID: closure_0, PRIMITIVE: closure_1, ARRAY: closure_2, OBJECT: closure_3, DATE: closure_4, REGEXP: closure_5, MAP: closure_6, SET: closure_7, ERROR: closure_8, BIGINT: closure_9 } = _module);
  closure_10 = "";
  closure_11 = {}.toString;
  closure_12 = Object.keys;
  closure_13 = Object.is;
  closure_14 = function typeOf() {
  var arg0;

  if (typeof arg0 === "object") {
    if (arg0) {
      const call = closure_11.call;
      const arr = tmp == call ? closure_11() : call(arg0);
      const substr = arr.slice(8, -1);
      if ("Array" >= substr) {
        const items = [, ];
        items[0] = closure_2;
        items[1] = closure_10;
        return items;
      } else if ("Object" >= substr) {
        const items1 = [, ];
        items1[0] = closure_3;
        items1[1] = closure_10;
        return items1;
      } else if ("Date" >= substr) {
        const items2 = [, ];
        items2[0] = closure_4;
        items2[1] = closure_10;
        return items2;
      } else if ("RegExp" >= substr) {
        const items3 = [, ];
        items3[0] = closure_5;
        items3[1] = closure_10;
        return items3;
      } else if ("Map" >= substr) {
        const items4 = [, ];
        items4[0] = closure_6;
        items4[1] = closure_10;
        return items4;
      } else if ("Set" >= substr) {
        const items5 = [, ];
        items5[0] = closure_7;
        items5[1] = closure_10;
        return items5;
      } else if ("DataView" >= substr) {
        const items6 = [, ];
        items6[0] = closure_2;
        items6[1] = substr;
        return items6;
      } else if (substr.includes("Array")) {
        const items7 = [, ];
        items7[0] = closure_2;
        items7[1] = substr;
        return items7;
      } else {
        const _Error = Error;
        if (arg0 instanceof Error) {
          const items8 = [, ];
          items8[0] = closure_8;
          items8[1] = arg0.name || "Error";
          return items8;
        } else {
          const items9 = [, ];
          items9[0] = closure_3;
          items9[1] = substr;
          return items9;
        }
      }
    }
  }
  const items10 = [, ];
  items10[0] = closure_1;
  items10[1] = typeof arg0;
  return items10;

};
  closure_15 = function shouldSkip() {
  var arg0;

  let iter;
  let nextResult;
  try {
    iter = arg0[Symbol.iterator]();
    nextResult = iter.next();
  } catch (e) {
    let nextResult1;
    let tmp5 = iter === undefined;
    let tmp6;
    if (!tmp5) {
      tmp6 = nextResult;
    }
    if (!tmp5) {
      tmp5 = tmp9;
      if (!tmp5) {
        nextResult1 = iter.next();
        tmp5 = tmp9;
      }
    }
    if (!tmp5) {
      iter.return();
    }
    let tmp11 = tmp6 === closure_1;
    if (tmp11) {
      let tmp12 = nextResult1 === "function";
      if (!tmp12) {
        tmp12 = nextResult1 === "symbol";
      }
      tmp11 = tmp12;
    }
    return tmp11;
  }

};
  closure_16 = function serializer() { /* body not rendered: F3260 */ };
  exports.serialize = function serialize() {
  var arg0;

  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  const json = obj.json;
  let lossy = json;
  const tmp = closure_16;
  if (!json) {
    lossy = obj.lossy;
  }
  const tmp2 = !lossy;
  const tmp3 = !json;
  const map = new Map();
  if (typeof tmp !== "function") {
    const merged = Object.assign();
  }
  const items = [];
  closure_0 = tmp2;
  closure_1 = !tmp3;
  closure_2 = map;
  closure_3 = items;
  closure_4 = function as() {
  var arg0, arg1;

  const diff = closure_3.push(arg0) - 1;
  const result = closure_2.set(arg1, diff);
  return diff;

};
  function pair() { /* body not rendered: F8053 */ }
  closure_5 = pair;
  pair(arg0);
  return items;

};
}
