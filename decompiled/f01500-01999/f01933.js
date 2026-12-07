function diffNestedProperty(arg0, arg1, arg2, arg3) {
  let length;
  let length2;
  if (!arg0) {
    if (arg1 >= arg2) {
      return arg0;
    }
  }
  if (arg1) {
    if (arg2) {
      const _Array3 = Array;
      if (!Array.isArray(arg1)) {
        const _Array4 = Array;
        if (!Array.isArray(arg2)) {
          return closure_1_9(arg0, arg1, arg2, arg3);
        }
      }
      const _Array5 = Array;
      if (Array.isArray(arg1)) {
        const _Array6 = Array;
        if (Array.isArray(arg2)) {
          const tmp36 = arg1.length < arg2.length ? arg1.length : arg2.length;
          let num13 = 0;
          let tmp37 = arg0;
          let num14 = 0;
          let tmp38 = arg0;
          if (0 < tmp36) {
            do {
              let tmp39 = closure_1_7;
              let num15 = 0;
              let tmp40 = tmp37;
              let tmp41 = arg3;
              tmp37 = closure_1_7(tmp37, arg1[num13], arg2[num13], arg3);
              num13 = num13 + 1;
              tmp38 = tmp37;
              num14 = num13;
            } while (num13 < tmp36);
          }
          let sum = num14;
          let tmp43 = tmp38;
          let tmp44 = tmp38;
          let sum1 = num14;
          if (num14 < arg1.length) {
            do {
              let arr2 = arg1[sum];
              let tmp46 = sum;
              let tmp48 = tmp43;
              if (arr2) {
                let _Array8 = Array;
                if (Array.isArray(arr2)) {
                  let num17 = 0;
                  let tmp54 = tmp43;
                  let tmp55 = tmp43;
                  if (0 < arr2.length) {
                    do {
                      let arr3 = arr2[num17];
                      let tmp56 = num17;
                      let tmp58 = tmp54;
                      if (arr3) {
                        let _Array9 = Array;
                        if (Array.isArray(arr3)) {
                          let num19 = 0;
                          let tmp64 = tmp54;
                          let tmp65 = tmp54;
                          if (0 < arr3.length) {
                            do {
                              let tmp66 = closure_1_8;
                              tmp64 = closure_1_8(tmp64, arr3[num19], arg3);
                              num19 = num19 + 1;
                              tmp65 = tmp64;
                              length2 = arr3.length;
                            } while (num19 < length2);
                          }
                          tmp58 = tmp65;
                        } else {
                          let tmp59 = closure_1_9;
                          let tmp60 = closure_1_2;
                          let num18 = 0;
                          let tmp61 = tmp54;
                          let tmp62 = arr3;
                          let tmp63 = arg3;
                          tmp58 = closure_1_9(tmp57, arr3, closure_1_2, arg3);
                        }
                      }
                      num17 = num17 + 1;
                      tmp54 = tmp58;
                      tmp55 = tmp58;
                    } while (num17 < arr2.length);
                  }
                  tmp48 = tmp55;
                } else {
                  let tmp49 = closure_1_9;
                  let tmp50 = closure_1_2;
                  let num16 = 0;
                  let tmp51 = tmp43;
                  let tmp52 = arr2;
                  let tmp53 = arg3;
                  tmp48 = closure_1_9(tmp47, arr2, closure_1_2, arg3);
                }
              }
              sum = sum + 1;
              tmp43 = tmp48;
              tmp44 = tmp48;
              sum1 = sum;
            } while (sum < arg1.length);
          }
          let tmp67 = tmp44;
          let tmp68 = tmp44;
          if (sum1 < arg2.length) {
            do {
              let tmp69 = arg2[sum1];
              let tmp70 = sum1;
              let tmp71 = tmp67;
              let tmp72 = tmp67;
              if (tmp69) {
                let tmp73 = closure_1_10;
                tmp72 = closure_1_10(tmp67, tmp69, arg3);
              }
              sum1 = sum1 + 1;
              tmp67 = tmp72;
              tmp68 = tmp72;
            } while (sum1 < arg2.length);
          }
          return tmp68;
        }
      }
      const _Array7 = Array;
      const tmp28 = closure_1_9;
      const _default = closure_1_0.default;
      if (Array.isArray(arg1)) {
        return tmp28(arg0, _default(arg1), arg2, arg3);
      } else {
        return tmp28(arg0, arg1, _default(arg2), arg3);
      }
    }
  }
  if (arg2) {
    return closure_1_10(arg0, arg2, arg3);
  } else if (arg1) {
    let tmp = arg0;
    if (arg1) {
      const _Array = Array;
      if (Array.isArray(arg1)) {
        let num4 = 0;
        let tmp8 = arg0;
        let tmp9 = arg0;
        if (0 < arg1.length) {
          do {
            let arr = arg1[num4];
            let tmp10 = num4;
            let tmp12 = tmp8;
            if (arr) {
              let _Array2 = Array;
              if (Array.isArray(arr)) {
                let num6 = 0;
                let tmp18 = tmp8;
                let tmp19 = tmp8;
                if (0 < arr.length) {
                  do {
                    let tmp20 = closure_1_8;
                    tmp18 = closure_1_8(tmp18, arr[num6], arg3);
                    num6 = num6 + 1;
                    tmp19 = tmp18;
                    length = arr.length;
                  } while (num6 < length);
                }
                tmp12 = tmp19;
              } else {
                let tmp13 = closure_1_9;
                let tmp14 = closure_1_2;
                let num5 = 0;
                let tmp15 = tmp8;
                let tmp16 = arr;
                let tmp17 = arg3;
                tmp12 = closure_1_9(tmp11, arr, closure_1_2, arg3);
              }
            }
            num4 = num4 + 1;
            tmp8 = tmp12;
            tmp9 = tmp12;
          } while (num4 < arg1.length);
        }
        tmp = tmp9;
      } else {
        tmp = closure_1_9(arg0, arg1, closure_1_2, arg3);
      }
    }
    return tmp;
  } else {
    return arg0;
  }
}
