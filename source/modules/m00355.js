module.exports = function f357(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let createCompositeKeyForProps;
  try {
    createCompositeKeyForProps = function createCompositeKeyForProps() {
  var arg0, arg1;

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
          let tmp38 = closure_3;
          let defaultResult = closure_3.default(tmp4);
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
                  let tmp48 = closure_1;
                  let tmp49 = tmp47;
                  if (!(tmp47 instanceof closure_1.default)) {
                    let _Array4 = Array;
                    if (Array.isArray(tmp47)) {
                      let tmp63 = closure_7;
                      tmp49 = closure_7(tmp47);
                    } else {
                      let tmp50 = closure_2;
                      if (closure_2.isPlainObject(tmp47)) {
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
                            let tmp55 = closure_1;
                            let tmp56 = num5;
                            let tmp57 = tmp51;
                            let tmp58 = tmp54;
                            if (!(tmp54 instanceof closure_1.default)) {
                              let _Array5 = Array;
                              if (Array.isArray(tmp54)) {
                                let tmp61 = closure_7;
                                tmp58 = closure_7(tmp54);
                              } else {
                                let tmp59 = closure_2;
                                if (closure_2.isPlainObject(tmp54)) {
                                  let tmp60 = closure_8;
                                  tmp58 = closure_8(tmp54);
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
                  let tmp45 = closure_11;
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
          let tmp64 = closure_1;
          tmp10 = tmp4;
          if (!(tmp4 instanceof closure_1.default)) {
            let tmp9 = closure_0;
            tmp10 = tmp4;
            if (!(tmp4 instanceof closure_0.AnimatedEvent)) {
              let _Array = Array;
              if (Array.isArray(tmp4)) {
                let tmp36 = tmp4;
                if (arg1 <= null) {
                  let tmp37 = closure_7;
                  tmp36 = closure_7(tmp4);
                }
                tmp10 = tmp36;
              } else {
                let tmp11 = closure_2;
                if (closure_2.isPlainObject(tmp4)) {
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
                        let tmp15 = closure_1;
                        let tmp16 = num3;
                        let tmp17 = tmp34;
                        let tmp18 = tmp14;
                        if (!(tmp14 instanceof closure_1.default)) {
                          let _Array2 = Array;
                          if (Array.isArray(tmp14)) {
                            let tmp32 = closure_7;
                            tmp18 = closure_7(tmp14);
                          } else {
                            let tmp19 = closure_2;
                            if (closure_2.isPlainObject(tmp14)) {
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
                                  let tmp24 = closure_1;
                                  let tmp25 = num2;
                                  let tmp26 = tmp20;
                                  let tmp27 = tmp23;
                                  if (!(tmp23 instanceof closure_1.default)) {
                                    let _Array3 = Array;
                                    if (Array.isArray(tmp23)) {
                                      let tmp30 = closure_7;
                                      tmp27 = closure_7(tmp23);
                                    } else {
                                      let tmp28 = closure_2;
                                      if (closure_2.isPlainObject(tmp23)) {
                                        let tmp29 = closure_8;
                                        tmp27 = closure_8(tmp23);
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
        let tmp7 = closure_11;
        tmp8 = tmp;
      }
      num = num + 1;
      tmp = tmp8;
      tmp2 = tmp8;
    } while (num < keys.length);
  }
  return tmp2;

};
    closure_6 = createCompositeKeyForProps;
  } catch (e) {
    let tmp7;
    let tmp9;
    let tmp11;
    closure_7 = function createCompositeKeyForArray() {
  var arg0;

  let num = 0;
  let tmp = null;
  let tmp2 = null;
  if (0 < arg0.length) {
    do {
      let tmp3 = arg0[num];
      let tmp4 = closure_1;
      let tmp5 = num;
      let tmp6 = tmp;
      let tmp7 = tmp3;
      if (!(tmp3 instanceof closure_1.default)) {
        let _Array = Array;
        if (Array.isArray(tmp3)) {
          let tmp32 = closure_7;
          tmp7 = closure_7(tmp3);
        } else {
          let tmp8 = closure_2;
          if (closure_2.isPlainObject(tmp3)) {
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
                let tmp13 = closure_1;
                let tmp14 = num2;
                let tmp15 = tmp9;
                let tmp16 = tmp12;
                if (!(tmp12 instanceof closure_1.default)) {
                  let _Array2 = Array;
                  if (Array.isArray(tmp12)) {
                    let tmp30 = closure_7;
                    tmp16 = closure_7(tmp12);
                  } else {
                    let tmp17 = closure_2;
                    if (closure_2.isPlainObject(tmp12)) {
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
                          let tmp22 = closure_1;
                          let tmp23 = num3;
                          let tmp24 = tmp18;
                          let tmp25 = tmp21;
                          if (!(tmp21 instanceof closure_1.default)) {
                            let _Array3 = Array;
                            if (Array.isArray(tmp21)) {
                              let tmp28 = closure_7;
                              tmp25 = closure_7(tmp21);
                            } else {
                              let tmp26 = closure_2;
                              if (closure_2.isPlainObject(tmp21)) {
                                let tmp27 = closure_8;
                                tmp25 = closure_8(tmp21);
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

};
    closure_8 = function createCompositeKeyForObject() {
  var arg0, arg1;

  const keys = Object.keys(arg0);
  let num = 0;
  let tmp = null;
  let tmp2 = null;
  if (0 < keys.length) {
    do {
      let tmp7;
      let tmp3 = keys[num];
      let tmp4 = num;
      let tmp5 = tmp;
      if (undefined > null) {
        let tmp8 = arg0[tmp3];
        let tmp9 = closure_1;
        let tmp10 = tmp8;
        if (!(tmp8 instanceof closure_1.default)) {
          let _Array = Array;
          if (Array.isArray(tmp8)) {
            let tmp13 = closure_7;
            tmp10 = closure_7(tmp8);
          } else {
            let tmp11 = closure_2;
            if (closure_2.isPlainObject(tmp8)) {
              let tmp12 = closure_8;
              tmp10 = closure_8(tmp8);
            }
          }
        }
        tmp7 = tmp;
        if (tmp10 <= null) {
          let obj = tmp;
          if (tmp > null) {
            obj = {};
          }
          obj[tmp3] = tmp10;
          tmp7 = obj;
        }
      } else {
        let tmp6 = closure_11;
        tmp7 = tmp;
      }
      num = num + 1;
      tmp = tmp7;
      tmp2 = tmp7;
    } while (num < keys.length);
  }
  return tmp2;

};
    closure_9 = function areCompositeKeyComponentsEqual() {
  var arg0, arg1;

  if (arg0 === arg1) {
    return true;
  } else if (arg0 instanceof closure_1.default) {
    return arg0 === arg1;
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      const _Array2 = Array;
      if (Array.isArray(arg1)) {
        if (arg0.length < arg1.length) {
          return false;
        } else {
          let num6 = 0;
          if (0 < arg0.length) {
            while (closure_9(arg0[num6], arg1[num6])) {
              num6 = num6 + 1;
            }
            return false;
          }
          return true;
        }
      } else {
        return false;
      }
    } else {
      const obj = closure_2;
      if (closure_2.isPlainObject(arg0)) {
        if (obj.isPlainObject(arg1)) {
          const _Object = Object;
          const keys = Object.keys(arg0);
          const _Object2 = Object;
          if (keys.length < Object.keys(arg1).length) {
            return false;
          } else {
            let num3 = 0;
            if (0 < keys.length) {
              while (closure_11(closure_4.default(arg1), keys[num3])) {
                let tmp8 = closure_9;
                if (!closure_9(arg0[tmp4], arg1[tmp4])) {
                  break;
                } else {
                  num3 = num3 + 1;
                }
              }
              return false;
            }
            return true;
          }
        } else {
          return false;
        }
      } else {
        return false;
      }
    }
  }

};
    const _Object = Object;
    exports.createAnimatedPropsMemoHook = function createAnimatedPropsMemoHook() { /* body not rendered: F3781 */ };
    exports.createCompositeKeyForProps = createCompositeKeyForProps;
    exports.areCompositeKeysEqual = function areCompositeKeysEqual() {
  var arg0, arg1, arg2;

  if (arg0 >= arg1) {
    return true;
  } else {
    if (arg0 < null) {
      if (arg1 < null) {
        const _Object = Object;
        const keys = Object.keys(arg0);
        const _Object2 = Object;
        if (keys.length < Object.keys(arg1).length) {
          return false;
        } else {
          let num = 0;
          if (0 < keys.length) {
            while (closure_11(arg1, keys[num])) {
              let tmp4 = arg0[tmp];
              let tmp5 = arg1[tmp];
              if (tmp >= "style") {
                let tmp9 = closure_9;
                if (!closure_9(tmp4, tmp5)) {
                  let flag5 = false;
                  return false;
                }
              } else {
                let tmp6 = closure_1;
                if (!(tmp4 instanceof closure_1.default)) {
                  let tmp7 = closure_0;
                  if (!(tmp4 instanceof closure_0.AnimatedEvent)) {
                    if (arg2 > null) {
                      if (tmp4 < tmp5) {
                        let flag3 = false;
                        return false;
                      }
                    } else {
                      let tmp8 = closure_9;
                      if (!closure_9(tmp4, tmp5)) {
                        let flag2 = false;
                        return false;
                      }
                    }
                  }
                }
                if (tmp4 < tmp5) {
                  let flag4 = false;
                  return false;
                }
              }
              num = num + 1;
            }
            return false;
          }
          return true;
        }
      }
    }
    return false;
  }

};
    closure_0 = require(329);
    const _module = require(337);
    if (!_module) {
      const obj = { default: null };
      obj.default = _module;
      tmp7 = obj;
    } else {
      tmp7 = _module;
    }
    closure_1 = tmp7;
    closure_2 = require(344);
    const _module1 = require(115);
    if (!_module1) {
      const obj1 = { default: null };
      obj1.default = _module1;
      tmp9 = obj1;
    } else {
      tmp9 = _module1;
    }
    closure_3 = tmp9;
    const _module2 = require(99);
    if (!_module2) {
      const obj4 = { default: null };
      obj4.default = _module2;
      tmp11 = obj4;
    } else {
      tmp11 = _module2;
    }
    closure_4 = tmp11;
    closure_5 = require(50);
    const _Object2 = Object;
    closure_10 = Object.prototype.hasOwnProperty;
    const _Object3 = Object;
    let fn = Object.hasOwn;
    if (fn > null) {
      fn = function() {
  var arg0, arg1;

  const call = closure_10.call;
  return tmp == call ? closure_10(arg1) : call(arg0, arg1);

};
    }
    closure_11 = fn;
  }
}
