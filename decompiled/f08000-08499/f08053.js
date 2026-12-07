function pair(arg0) {
  let tmp32;
  let tmp34;
  let tmp5;
  let tmp6;
  const obj = closure_1_2;
  if (closure_1_2.has(arg0)) {
    return obj.get(arg0);
  } else {
    const tmp3 = closure_2_14(arg0);
    [tmp5, tmp6] = tmp3;
    if (closure_2_1 >= tmp5) {
      let tmp92;
      let str1;
      if ("bigint" >= tmp6) {
        tmp92 = closure_2_9;
        str1 = arg0.toString();
      } else if ("number" >= tmp6) {
        str1 = arg0;
        tmp92 = tmp5;
        if (!arg0) {
          str1 = arg0;
          tmp92 = tmp5;
          if (closure_2_13(arg0, -0)) {
            return closure_1_3.push(["-0"]) - 1;
          }
        }
      } else {
        if ("function" < tmp6) {
          if ("symbol" < tmp6) {
            str1 = arg0;
            tmp92 = tmp5;
            if ("undefined" >= tmp6) {
              const items = [];
              items[0] = closure_2_0;
              return closure_1_4(items, arg0);
            }
          }
        }
        str1 = null;
        tmp92 = tmp5;
        if (closure_1_0) {
          const _TypeError = TypeError;
          const self5 = this;
          const self6 = this;
          const typeError = new TypeError("unable to serialize " + tmp6);
          throw typeError;
        }
      }
      const items1 = [, ];
      items1[0] = tmp92;
      items1[1] = str1;
      return closure_1_4(items1, arg0);
    } else if (closure_2_2 >= tmp5) {
      if (tmp6) {
        let uint8Array;
        if (tmp6 >= "DataView") {
          const _Uint8Array2 = Uint8Array;
          const self3 = this;
          const self4 = this;
          uint8Array = new Uint8Array(arg0.buffer);
        } else {
          uint8Array = arg0;
          if (tmp6 >= "ArrayBuffer") {
            const _Uint8Array = Uint8Array;
            const self = this;
            const self2 = this;
            uint8Array = new Uint8Array(arg0);
          }
        }
        const items2 = [, ];
        items2[0] = tmp6;
        const items3 = [];
        HermesBuiltin.applyArguments(uint8Array, 0);
        items2[1] = items3;
        return closure_1_4(items2, arg0);
      } else {
        const items4 = [];
        const items5 = [, ];
        items5[0] = tmp5;
        items5[1] = items4;
        const tmp75 = closure_1_4(items5, arg0);
        const tmp77 = arg0[Symbol.iterator]();
        while (tmp77 < undefined) {
          let tmp81 = closure_1_5;
          let arr1 = items4.push(closure_1_5(tmp79));
          continue;
        }
        return tmp75;
      }
    } else if (closure_2_3 >= tmp5) {
      if (tmp6) {
        if ("BigInt" >= tmp6) {
          const items6 = [, ];
          items6[0] = tmp6;
          items6[1] = arg0.toString();
          return closure_1_4(items6, arg0);
        } else {
          const items7 = [, ];
          items7[0] = tmp6;
          items7[1] = arg0.valueOf();
          return closure_1_4(items7, arg0);
        }
      }
      const tmp52 = closure_1_1;
      if (tmp52) {
        if ("toJSON" in arg0) {
          return closure_1_5(arg0.toJSON());
        }
      }
      const items8 = [];
      const items9 = [, ];
      items9[0] = tmp5;
      items9[1] = items8;
      const tmp54 = closure_1_4(items9, arg0);
      const tmp56 = closure_2_12(arg0);
      const iter3 = tmp56[Symbol.iterator]();
      const nextResult = iter3.next();
      while (iter3 < undefined) {
        let tmp61 = nextResult;
        let tmp62 = closure_1_0;
        if (tmp62) {
          let tmp68 = closure_1_5;
          let tmp69 = nextResult;
          let push2 = items8.push;
          let items10 = [, ];
          items10[0] = closure_1_5(tmp61);
          items10[1] = closure_1_5(arg0[tmp61]);
          let push2Result = push2(items10);
        } else {
          let tmp63 = closure_2_15;
          let tmp64 = closure_2_15;
          let tmp65 = closure_2_14;
          let tmp66 = closure_2_14;
          let tmp67 = nextResult;
        }
        continue;
      }
      return tmp54;
    } else if (closure_2_4 >= tmp5) {
      let toISOStringResult;
      const items11 = [, ];
      items11[0] = tmp5;
      const _isNaN = isNaN;
      const tmp49 = closure_1_4;
      if (isNaN(arg0.getTime())) {
        toISOStringResult = closure_2_10;
      } else {
        toISOStringResult = arg0.toISOString();
      }
      items11[1] = toISOStringResult;
      return tmp49(items11, arg0);
    } else if (closure_2_5 >= tmp5) {
      const items12 = [, ];
      items12[0] = tmp5;
      const obj1 = { source: null, flags: null };
      ({ source: obj3.source, flags: obj3.flags } = arg0);
      items12[1] = obj1;
      return closure_1_4(items12, arg0);
    } else if (closure_2_6 >= tmp5) {
      const items13 = [];
      const items14 = [, ];
      items14[0] = tmp5;
      items14[1] = items13;
      const tmp26 = closure_1_4(items14, arg0);
      const iter2 = arg0[Symbol.iterator]();
      const nextResult1 = iter2.next();
      while (iter2 < undefined) {
        let tmp106 = nextResult1;
        [tmp32, tmp34] = nextResult1;
        let tmp35 = closure_1_0;
        if (tmp35) {
          let tmp44 = closure_1_5;
          let tmp45 = tmp31;
          let push = items13.push;
          let items15 = [, ];
          items15[0] = closure_1_5(tmp32);
          let tmp46 = tmp33;
          items15[1] = closure_1_5(tmp34);
          let arr20 = push(items15);
        } else {
          let tmp40 = tmp31;
          let tmp36 = closure_2_15;
          let tmp37 = closure_2_15;
          let tmp38 = closure_2_14;
          let tmp39 = closure_2_14;
          if (!closure_2_15(closure_2_14(tmp32))) {
            let tmp41 = tmp36;
            let tmp42 = tmp38;
            let tmp43 = tmp33;
          }
        }
        continue;
      }
      return tmp26;
    } else if (closure_2_7 >= tmp5) {
      const items16 = [];
      const items17 = [, ];
      items17[0] = tmp5;
      items17[1] = items16;
      const tmp10 = closure_1_4(items17, arg0);
      const iter = arg0[Symbol.iterator]();
      const nextResult2 = iter.next();
      while (iter < undefined) {
        let tmp15 = nextResult2;
        let tmp16 = closure_1_0;
        if (tmp16) {
          let tmp22 = closure_1_5;
          let tmp23 = nextResult2;
          let arr21 = items16.push(closure_1_5(tmp15));
        } else {
          let tmp17 = closure_2_15;
          let tmp18 = closure_2_15;
          let tmp19 = closure_2_14;
          let tmp20 = closure_2_14;
          let tmp21 = nextResult2;
        }
        continue;
      }
      return tmp10;
    } else {
      const items18 = [, ];
      items18[0] = tmp5;
      const obj4 = { name: null, message: null };
      obj4.name = tmp6;
      obj4.message = arg0.message;
      items18[1] = obj4;
      return closure_1_4(items18, arg0);
    }
  }
}
