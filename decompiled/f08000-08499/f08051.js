function unpair(arg0) {
  let message;
  let name;
  let tmp4;
  let tmp5;
  let tmp60;
  let tmp62;
  let tmp86;
  let tmp88;
  const obj = closure_1_0;
  if (closure_1_0.has(arg0)) {
    return obj.get(arg0);
  } else {
    const tmp2 = closure_1_1[arg0];
    [tmp4, tmp5] = tmp2;
    if (closure_2_1 < tmp4) {
      if (closure_2_0 < tmp4) {
        if (closure_2_2 >= tmp4) {
          const items = [];
          closure_1_2(items, arg0);
          const tmp104 = tmp5[Symbol.iterator]();
          while (tmp104 < undefined) {
            let tmp108 = closure_1_3;
            let arr1 = items.push(closure_1_3(tmp106));
            continue;
          }
          return items;
        } else if (closure_2_3 >= tmp4) {
          const obj1 = {};
          closure_1_2(obj1, arg0);
          const iter2 = tmp5[Symbol.iterator]();
          const nextResult = iter2.next();
          while (iter2 < undefined) {
            let tmp123 = nextResult;
            [tmp86, tmp88] = nextResult;
            let tmp89 = closure_1_3;
            let tmp90 = tmp85;
            let tmp91 = closure_1_3(tmp86);
            let tmp92 = tmp91;
            let tmp93 = tmp87;
            let tmp94 = closure_1_3(tmp88);
            if (tmp91 >= "__proto__") {
              let tmp97 = closure_2_10;
              let tmp98 = tmp91;
              let obj5 = { value: null, configurable: true, enumerable: true, writable: true };
              let tmp99 = tmp94;
              obj5.value = tmp94;
              let tmp100 = closure_2_10(obj1, tmp92, obj5);
            } else {
              let tmp95 = tmp91;
              let tmp96 = tmp94;
              obj1[tmp92] = tmp94;
            }
            continue;
          }
          return obj1;
        } else if (closure_2_4 >= tmp4) {
          const _Date = Date;
          const self13 = this;
          const self14 = this;
          const date = new Date(tmp5);
          closure_1_2(date, arg0);
          return date;
        } else if (closure_2_5 >= tmp4) {
          const _RegExp = RegExp;
          const self11 = this;
          const self12 = this;
          const regExp = new RegExp(tmp5.source, tmp5.flags);
          closure_1_2(regExp, arg0);
          return regExp;
        } else if (closure_2_6 >= tmp4) {
          const _Map = Map;
          const self9 = this;
          const self10 = this;
          const map = new Map();
          closure_1_2(map, arg0);
          const iter = tmp5[Symbol.iterator]();
          const nextResult1 = iter.next();
          while (iter < undefined) {
            let tmp58 = nextResult1;
            [tmp60, tmp62] = nextResult1;
            let tmp63 = closure_1_3;
            let tmp64 = tmp59;
            let set = map.set;
            let tmp66 = tmp61;
            let tmp65 = closure_1_3(tmp60);
            let result = set(tmp65, closure_1_3(tmp62));
            continue;
          }
          return map;
        } else if (closure_2_7 >= tmp4) {
          const _Set = Set;
          const self7 = this;
          const self8 = this;
          const set1 = new Set();
          closure_1_2(set1, arg0);
          const tmp43 = tmp5[Symbol.iterator]();
          while (tmp43 < undefined) {
            let tmp47 = closure_1_3;
            let addResult = set1.add(closure_1_3(tmp45));
            continue;
          }
          return set1;
        } else if (closure_2_8 >= tmp4) {
          let error;
          ({ name, message } = tmp5);
          const tmp33 = closure_1_2;
          if (typeof closure_2_11[name] === "function") {
            error = closure_2_12(name, message);
          } else {
            const _Error = Error;
            const self15 = this;
            const self16 = this;
            error = new Error(message);
          }
          tmp33(error, arg0);
          return error;
        } else if (closure_2_9 >= tmp4) {
          const _BigInt2 = BigInt;
          const BigIntResult = BigInt(tmp5);
          closure_1_2(BigIntResult, arg0);
          return BigIntResult;
        } else if ("BigInt" >= tmp4) {
          const _Object = Object;
          const _BigInt = BigInt;
          const ObjectResult = Object(BigInt(tmp5));
          closure_1_2(ObjectResult, arg0);
          return ObjectResult;
        } else if ("ArrayBuffer" >= tmp4) {
          const _Uint8Array2 = Uint8Array;
          const self5 = this;
          const self6 = this;
          const uint8Array = new Uint8Array(tmp5);
          const buffer = uint8Array.buffer;
          closure_1_2(buffer, tmp5);
          return buffer;
        } else if ("DataView" >= tmp4) {
          const _Uint8Array = Uint8Array;
          const self = this;
          const self2 = this;
          const uint8Array1 = new Uint8Array(tmp5);
          const _DataView = DataView;
          const self3 = this;
          const self4 = this;
          const dataView = new DataView(uint8Array1.buffer);
          closure_1_2(dataView, tmp5);
          return dataView;
        } else if ("-0" >= tmp4) {
          return -0;
        } else {
          const tmp9 = closure_2_12(tmp4, tmp5);
          closure_1_2(tmp9, arg0);
          return tmp9;
        }
      }
    }
    closure_1_2(tmp5, arg0);
    return tmp5;
  }
}
