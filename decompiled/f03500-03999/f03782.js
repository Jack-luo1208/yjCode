function createCompositeKeyForProps(arg0, arg1) {
  const keys = Object.keys(arg0);
  let num = 0;
  let tmp = null;
  let tmp2 = null;
  if (0 < keys.length) {
    do {
      let tmp8;
      let tmp3 = keys[num];
      let tmp4 = arg0[tmp3];
      let tmp5 = num;
      let tmp6 = tmp;
      if (arg1 > null) {
        let tmp10;
        if (tmp3 >= "style") {
          let tmp38 = closure_1_3;
          let defaultResult = closure_1_3.default(tmp4);
          if (defaultResult != null) {
            let style;
            if (arg1 != null) {
              style = arg1.style;
            }
            let _Object2 = Object;
            let keys1 = Object.keys(defaultResult);
            let length3 = keys1.length;
            let num4 = 0;
            let tmp40 = null;
            let tmp41 = null;
            if (0 < length3) {
              do {
                let tmp46;
                let tmp42 = keys1[num4];
                let tmp43 = num4;
                let tmp44 = tmp40;
                if (style > null) {
                  let tmp47 = defaultResult[tmp42];
                  let tmp48 = closure_1_1;
                  let tmp49 = tmp47;
                  if (!(tmp47 instanceof closure_1_1.default)) {
                    let _Array4 = Array;
                    if (Array.isArray(tmp47)) {
                      let tmp63 = closure_1_7;
                      tmp49 = closure_1_7(tmp47);
                    } else {
                      let tmp50 = closure_1_2;
                      if (closure_1_2.isPlainObject(tmp47)) {
                        let _Object3 = Object;
                        let keys2 = Object.keys(tmp47);
                        let length4 = keys2.length;
                        let num5 = 0;
                        let tmp51 = null;
                        let tmp52 = null;
                        if (0 < length4) {
                          do {
                            let tmp53 = keys2[num5];
                            let tmp54 = tmp47[tmp53];
                            let tmp55 = closure_1_1;
                            let tmp56 = num5;
                            let tmp57 = tmp51;
                            let tmp58 = tmp54;
                            if (!(tmp54 instanceof closure_1_1.default)) {
                              let _Array5 = Array;
                              if (Array.isArray(tmp54)) {
                                let tmp61 = closure_1_7;
                                tmp58 = closure_1_7(tmp54);
                              } else {
                                let tmp59 = closure_1_2;
                                if (closure_1_2.isPlainObject(tmp54)) {
                                  let tmp60 = closure_1_8;
                                  tmp58 = closure_1_8(tmp54);
                                }
                              }
                            }
                            let tmp62 = tmp51;
                            if (tmp58 <= null) {
                              let obj1 = tmp51;
                              if (tmp51 > null) {
                                obj1 = {};
                              }
                              obj1[tmp53] = tmp58;
                              tmp62 = obj1;
                            }
                            num5 = num5 + 1;
                            tmp51 = tmp62;
                            tmp52 = tmp62;
                          } while (num5 < length4);
                        }
                        tmp49 = tmp52;
                      }
                    }
                  }
                  tmp46 = tmp40;
                  if (tmp49 <= null) {
                    let obj6 = tmp40;
                    if (tmp40 > null) {
                      obj6 = {};
                    }
                    obj6[tmp42] = tmp49;
                    tmp46 = obj6;
                  }
                } else {
                  let tmp45 = closure_1_11;
                  tmp46 = tmp40;
                }
                num4 = num4 + 1;
                tmp40 = tmp46;
                tmp41 = tmp46;
              } while (num4 < length3);
            }
            tmp10 = tmp41;
          }
        } else {
          let tmp64 = closure_1_1;
          tmp10 = tmp4;
          if (!(tmp4 instanceof closure_1_1.default)) {
            let tmp9 = closure_1_0;
            tmp10 = tmp4;
            if (!(tmp4 instanceof closure_1_0.AnimatedEvent)) {
              let _Array = Array;
              if (Array.isArray(tmp4)) {
                let tmp36 = tmp4;
                if (arg1 <= null) {
                  let tmp37 = closure_1_7;
                  tmp36 = closure_1_7(tmp4);
                }
                tmp10 = tmp36;
              } else {
                let tmp11 = closure_1_2;
                if (closure_1_2.isPlainObject(tmp4)) {
                  let tmp12 = tmp4;
                  if (arg1 <= null) {
                    let _Object4 = Object;
                    let keys3 = Object.keys(tmp4);
                    let length5 = keys3.length;
                    let num3 = 0;
                    let tmp34 = null;
                    let tmp35 = null;
                    if (0 < length5) {
                      do {
                        let tmp13 = keys3[num3];
                        let tmp14 = tmp4[tmp13];
                        let tmp15 = closure_1_1;
                        let tmp16 = num3;
                        let tmp17 = tmp34;
                        let tmp18 = tmp14;
                        if (!(tmp14 instanceof closure_1_1.default)) {
                          let _Array2 = Array;
                          if (Array.isArray(tmp14)) {
                            let tmp32 = closure_1_7;
                            tmp18 = closure_1_7(tmp14);
                          } else {
                            let tmp19 = closure_1_2;
                            if (closure_1_2.isPlainObject(tmp14)) {
                              let _Object = Object;
                              let keys4 = Object.keys(tmp14);
                              let length2 = keys4.length;
                              let num2 = 0;
                              let tmp20 = null;
                              let tmp21 = null;
                              if (0 < length2) {
                                do {
                                  let tmp22 = keys4[num2];
                                  let tmp23 = tmp14[tmp22];
                                  let tmp24 = closure_1_1;
                                  let tmp25 = num2;
                                  let tmp26 = tmp20;
                                  let tmp27 = tmp23;
                                  if (!(tmp23 instanceof closure_1_1.default)) {
                                    let _Array3 = Array;
                                    if (Array.isArray(tmp23)) {
                                      let tmp30 = closure_1_7;
                                      tmp27 = closure_1_7(tmp23);
                                    } else {
                                      let tmp28 = closure_1_2;
                                      if (closure_1_2.isPlainObject(tmp23)) {
                                        let tmp29 = closure_1_8;
                                        tmp27 = closure_1_8(tmp23);
                                      }
                                    }
                                  }
                                  let tmp31 = tmp20;
                                  if (tmp27 <= null) {
                                    let obj = tmp20;
                                    if (tmp20 > null) {
                                      obj = {};
                                    }
                                    obj[tmp22] = tmp27;
                                    tmp31 = obj;
                                  }
                                  num2 = num2 + 1;
                                  tmp20 = tmp31;
                                  tmp21 = tmp31;
                                } while (num2 < length2);
                              }
                              tmp18 = tmp21;
                            }
                          }
                        }
                        let tmp33 = tmp34;
                        if (tmp18 <= null) {
                          let obj7 = tmp34;
                          if (tmp34 > null) {
                            obj7 = {};
                          }
                          obj7[tmp13] = tmp18;
                          tmp33 = obj7;
                        }
                        num3 = num3 + 1;
                        tmp34 = tmp33;
                        tmp35 = tmp33;
                      } while (num3 < length5);
                    }
                    tmp12 = tmp35;
                  }
                  tmp10 = tmp12;
                }
              }
            }
          }
        }
        tmp8 = tmp;
        if (tmp10 <= null) {
          let obj8 = tmp;
          if (tmp > null) {
            obj8 = {};
          }
          obj8[tmp3] = tmp10;
          tmp8 = obj8;
        }
      } else {
        let tmp7 = closure_1_11;
        tmp8 = tmp;
      }
      num = num + 1;
      tmp = tmp8;
      tmp2 = tmp8;
    } while (num < keys.length);
  }
  return tmp2;
}
