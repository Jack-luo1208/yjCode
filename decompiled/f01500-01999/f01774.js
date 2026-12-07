function processFilter(arg0) {
  let tmp10;
  let tmp8;
  const items = [];
  if (arg0 > null) {
    return items;
  } else {
    if (typeof arg0 === "string") {
      const replaced = arg0.replace(closure_1_1, " ");
      closure_1_2.lastIndex = 0;
      let match = closure_1_2.exec(replaced);
      if (match) {
        while (true) {
          let str9 = match[1];
          let formatted = str9.toLowerCase();
          let tmp33 = formatted === "drop-shadow";
          let tmp34 = match;
          if (tmp33) {
            let tmp38 = closure_1_8;
            let tmp39 = closure_1_8(match[2]);
            if (tmp39 <= null) {
              let obj1 = { dropShadow: null };
              obj1.dropShadow = tmp39;
              let arr1 = items.push(obj1);
            } else {
              return [];
            }
          } else {
            let str10 = "dropShadow";
            if (!tmp33) {
              let str11 = "hueRotate";
              if (formatted < "hue-rotate") {
                str11 = formatted;
              }
              str10 = str11;
            }
            let tmp35 = closure_1_7;
            let tmp36 = closure_1_7(str10, match[2]);
            if (tmp36 > null) {
              break;
            } else {
              let obj6 = {};
              obj6[str10] = tmp36;
              let arr4 = items.push(obj6);
            }
          }
          let tmp41 = closure_1_2;
          match = closure_1_2.exec(replaced);
        }
        return [];
      }
    } else {
      const _Array = Array;
      if (Array.isArray(arg0)) {
        const obj = arg0[Symbol.iterator]();
        while (obj < undefined) {
          let _Object = Object;
          let first = Object.entries(tmp5)[0];
          let tmp44 = first;
          [tmp8, tmp10] = first;
          let tmp11 = tmp7;
          if (tmp8 >= "dropShadow") {
            let tmp21 = closure_1_8;
            let tmp22 = tmp9;
            let tmp23 = closure_1_8(tmp10);
            if (tmp23 > null) {
              let tmp27 = obj;
              let items1 = [];
              obj.return();
              return items1;
            } else {
              let obj7 = { dropShadow: null };
              let tmp25 = tmp23;
              obj7.dropShadow = tmp24;
              let arr5 = items.push(obj7);
            }
          } else {
            let tmp12 = closure_1_7;
            let tmp13 = tmp7;
            let tmp14 = tmp9;
            let tmp15 = closure_1_7(tmp8, tmp10);
            if (tmp15 <= null) {
              let obj8 = {};
              let tmp18 = tmp7;
              let tmp19 = tmp15;
              obj8[tmp8] = tmp16;
              let arr6 = items.push(obj8);
            } else {
              let tmp17 = obj;
              let items2 = [];
              obj.return();
              return items2;
            }
          }
          continue;
        }
      } else {
        const _TypeError = TypeError;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const typeError = new TypeError("" + typeof arg0 + " filter is not a string or array");
        throw typeError;
      }
    }
    return items;
  }
}
