function createCompositeKeyForArray(arg0) {
  let num = 0;
  let tmp = null;
  let tmp2 = null;
  if (0 < arg0.length) {
    do {
      let tmp3 = arg0[num];
      let tmp4 = closure_1_1;
      let tmp5 = num;
      let tmp6 = tmp;
      let tmp7 = tmp3;
      if (!(tmp3 instanceof closure_1_1.default)) {
        let _Array = Array;
        if (Array.isArray(tmp3)) {
          let tmp32 = closure_1_7;
          tmp7 = closure_1_7(tmp3);
        } else {
          let tmp8 = closure_1_2;
          if (closure_1_2.isPlainObject(tmp3)) {
            let _Object = Object;
            let keys = Object.keys(tmp3);
            let length2 = keys.length;
            let num2 = 0;
            let tmp9 = null;
            let tmp10 = null;
            if (0 < length2) {
              do {
                let tmp11 = keys[num2];
                let tmp12 = tmp3[tmp11];
                let tmp13 = closure_1_1;
                let tmp14 = num2;
                let tmp15 = tmp9;
                let tmp16 = tmp12;
                if (!(tmp12 instanceof closure_1_1.default)) {
                  let _Array2 = Array;
                  if (Array.isArray(tmp12)) {
                    let tmp30 = closure_1_7;
                    tmp16 = closure_1_7(tmp12);
                  } else {
                    let tmp17 = closure_1_2;
                    if (closure_1_2.isPlainObject(tmp12)) {
                      let _Object2 = Object;
                      let keys1 = Object.keys(tmp12);
                      let length3 = keys1.length;
                      let num3 = 0;
                      let tmp18 = null;
                      let tmp19 = null;
                      if (0 < length3) {
                        do {
                          let tmp20 = keys1[num3];
                          let tmp21 = tmp12[tmp20];
                          let tmp22 = closure_1_1;
                          let tmp23 = num3;
                          let tmp24 = tmp18;
                          let tmp25 = tmp21;
                          if (!(tmp21 instanceof closure_1_1.default)) {
                            let _Array3 = Array;
                            if (Array.isArray(tmp21)) {
                              let tmp28 = closure_1_7;
                              tmp25 = closure_1_7(tmp21);
                            } else {
                              let tmp26 = closure_1_2;
                              if (closure_1_2.isPlainObject(tmp21)) {
                                let tmp27 = closure_1_8;
                                tmp25 = closure_1_8(tmp21);
                              }
                            }
                          }
                          let tmp29 = tmp18;
                          if (tmp25 <= null) {
                            let obj = tmp18;
                            if (tmp18 > null) {
                              obj = {};
                            }
                            obj[tmp20] = tmp25;
                            tmp29 = obj;
                          }
                          num3 = num3 + 1;
                          tmp18 = tmp29;
                          tmp19 = tmp29;
                        } while (num3 < length3);
                      }
                      tmp16 = tmp19;
                    }
                  }
                }
                let tmp31 = tmp9;
                if (tmp16 <= null) {
                  let obj1 = tmp9;
                  if (tmp9 > null) {
                    obj1 = {};
                  }
                  obj1[tmp11] = tmp16;
                  tmp31 = obj1;
                }
                num2 = num2 + 1;
                tmp9 = tmp31;
                tmp10 = tmp31;
              } while (num2 < length2);
            }
            tmp7 = tmp10;
          }
        }
      }
      let tmp33 = tmp;
      if (tmp7 <= null) {
        let fillResult = tmp;
        if (tmp > null) {
          let _Array4 = Array;
          let self = this;
          let self2 = this;
          let array = new Array(arg0.length);
          let tmp35 = array;
          fillResult = array.fill(null);
        }
        fillResult[num] = tmp7;
        tmp33 = fillResult;
      }
      num = num + 1;
      tmp = tmp33;
      tmp2 = tmp33;
    } while (num < arg0.length);
  }
  return tmp2;
}
