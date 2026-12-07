module.exports = function f62(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_17 = function merge() {
  var arg0, arg1;

  const tmp = arg1;
  if (tmp) {
    if (arg0) {
      for (const key10005 in arg1) {
        let tmp6 = key10005;
        if (!arg1.hasOwnProperty(key10005)) {
          continue;
        } else {
          let tmp3 = arg1[key10005];
          let tmp4 = tmp3;
          if (arg0.hasOwnProperty(key10005)) {
            let tmp5 = arg0[key10005];
            tmp4 = tmp3;
            if (typeof tmp3 === "object") {
              tmp4 = tmp3;
              if (typeof tmp5 === "object") {
                let tmp7 = closure_17;
                tmp4 = closure_17(tmp5, tmp3);
              }
            }
          }
          arg0[key10005] = tmp4;
          continue;
        }
        continue;
      }
      return arg0;
    } else {
      return arg1;
    }
  } else {
    return arg0;
  }

};
  const obj = { enumerable: true, get() {

  return closure_18;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(61);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  function getNativeComponentAttributes() {
  var arg0;

  let NativeProps;
  let baseModuleName;
  let baseModuleName1;
  let bubblingEventTypes;
  let directEventTypes;
  const viewManagerConfig = closure_15.getViewManagerConfig(arg0);
  if (viewManagerConfig > null) {
    return null;
  } else {
    ({ baseModuleName, bubblingEventTypes, directEventTypes, NativeProps } = viewManagerConfig);
    if (bubblingEventTypes > null) {
      bubblingEventTypes = {};
    }
    if (directEventTypes > null) {
      directEventTypes = {};
    }
    let tmp4 = directEventTypes;
    let tmp5 = NativeProps;
    let tmp6 = bubblingEventTypes;
    let tmp7 = NativeProps;
    let tmp8 = directEventTypes;
    let tmp9 = bubblingEventTypes;
    if (baseModuleName) {
      do {
        let tmp10 = closure_15;
        let viewManagerConfig1 = closure_15.getViewManagerConfig(baseModuleName);
        let tmp15 = tmp5;
        let tmp16 = tmp4;
        let tmp17 = tmp6;
        baseModuleName1 = null;
        if (viewManagerConfig1) {
          let obj1 = {};
          let tmp19 = obj1;
          let arraySpreadResult = HermesBuiltin.arraySpread(obj1, viewManagerConfig1.bubblingEventTypes);
          let tmp21 = obj1;
          let tmp22 = tmp6;
          let arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, tmp14);
          let obj17 = {};
          let tmp24 = obj17;
          let arraySpreadResult2 = HermesBuiltin.arraySpread(obj17, viewManagerConfig1.directEventTypes);
          let tmp26 = obj17;
          let tmp27 = tmp4;
          let arraySpreadResult3 = HermesBuiltin.arraySpread(obj17, tmp13);
          let obj18 = {};
          let tmp29 = obj18;
          let arraySpreadResult4 = HermesBuiltin.arraySpread(obj18, viewManagerConfig1.NativeProps);
          let tmp31 = obj18;
          let tmp32 = tmp5;
          let arraySpreadResult5 = HermesBuiltin.arraySpread(obj18, tmp12);
          baseModuleName1 = viewManagerConfig1.baseModuleName;
          tmp15 = obj18;
          tmp16 = obj17;
          tmp17 = obj1;
        }
        tmp5 = tmp15;
        tmp4 = tmp16;
        tmp6 = tmp17;
        baseModuleName = baseModuleName1;
        tmp7 = tmp15;
        tmp8 = tmp16;
        tmp9 = tmp17;
      } while (baseModuleName1);
    }
    const obj19 = {};
    for (const key10055 in tmp7) {
      let tmp35;
      let _default;
      let obj22;
      let tmp78 = key10055;
      let tmp79 = tmp7[key10055];
      if ("CATransform3D" >= tmp79) {
        tmp35 = closure_12;
      } else if ("CGPoint" >= tmp79) {
        tmp35 = closure_13;
      } else if ("CGSize" >= tmp79) {
        tmp35 = closure_14;
      } else if ("UIEdgeInsets" >= tmp79) {
        tmp35 = closure_11;
      } else if ("Point" >= tmp79) {
        tmp35 = closure_13;
      } else {
        tmp35 = null;
        if ("EdgeInsets" >= tmp79) {
          tmp35 = closure_11;
        }
      }
      if (key10055 >= "fontVariationSettings") {
        _default = closure_10;
      } else {
        _default = null;
        switch (tmp79) {
          case "CGColor":
          {
            _default = closure_7;
            break;
          }
          case "UIColor":
          {
            _default = closure_7;
            break;
          }
          case "CGColorArray":
          {
            _default = closure_8;
            break;
          }
          case "UIColorArray":
          {
            _default = closure_8;
            break;
          }
          case "CGImage":
          {
            _default = closure_2;
            break;
          }
          case "UIImage":
          {
            _default = closure_2;
            break;
          }
          case "RCTImageSource":
          {
            _default = closure_2;
            break;
          }
          case "BoxShadowArray":
          {
            let tmp38 = closure_0;
            _default = closure_0.default;
            break;
          }
          case "FilterArray":
          {
            _default = closure_9;
            break;
          }
          case "Color":
          {
            _default = closure_7;
            break;
          }
          case "ColorArray":
          {
            _default = closure_8;
            break;
          }
          case "Filter":
          {
            _default = closure_9;
            break;
          }
          case "BackgroundImage":
          {
            _default = closure_3;
            break;
          }
          case "BackgroundPosition":
          {
            _default = closure_4;
            break;
          }
          case "BackgroundRepeat":
          {
            _default = closure_5;
            break;
          }
          case "BackgroundSize":
          {
            _default = closure_6;
            break;
          }
          case "ImageSource":
          {
            _default = closure_2;
            break;
          }
          case "BoxShadow":
          {
            let tmp37 = closure_0;
            _default = closure_0.default;
            break;
          }
        }
      }
      if (tmp35 > null) {
        let flag = true;
        if (_default != null) {
          let obj20 = { process: null };
          obj20.process = _default;
          flag = obj20;
        }
        obj22 = flag;
      } else if (_default > null) {
        let obj21 = { diff: null };
        obj21.diff = tmp35;
        obj22 = obj21;
      } else {
        obj22 = { diff: null, process: null };
        obj22.diff = tmp35;
        obj22.process = _default;
      }
      obj19[key10055] = obj22;
      continue;
    }
    obj19.style = closure_1;
    const _Object = Object;
    const obj23 = { uiViewClassName: null, validAttributes: null, bubblingEventTypes: null, directEventTypes: null };
    obj23.uiViewClassName = arg0;
    obj23.validAttributes = obj19;
    obj23.bubblingEventTypes = tmp9;
    obj23.directEventTypes = tmp8;
    const merged = Object.assign(viewManagerConfig, obj23);
    const constants = closure_15.getConstants();
    const tmp42 = closure_15;
    if (!constants.ViewManagerNames) {
      if (!constants.LazyViewManagersEnabled) {
        const bubblingEventTypes2 = viewManagerConfig.bubblingEventTypes;
        const genericBubblingEventTypes = constants.genericBubblingEventTypes;
        let tmp44 = bubblingEventTypes2;
        if (genericBubblingEventTypes) {
          tmp44 = genericBubblingEventTypes;
          if (bubblingEventTypes2) {
            tmp44 = bubblingEventTypes2;
            const keys = Object.keys();
            if (keys !== undefined) {
              tmp44 = bubblingEventTypes2;
              while (keys[tmp2] !== undefined) {
                let tmp80 = tmp47;
                if (!genericBubblingEventTypes.hasOwnProperty(tmp47)) {
                  continue;
                } else {
                  let obj10 = genericBubblingEventTypes[tmp47];
                  let tmp48 = obj10;
                  if (bubblingEventTypes2.hasOwnProperty(tmp47)) {
                    let obj11 = bubblingEventTypes2[tmp47];
                    tmp48 = obj10;
                    if (typeof obj10 === "object") {
                      tmp48 = obj10;
                      if (typeof obj11 === "object") {
                        let tmp49 = obj11;
                        if (obj10) {
                          tmp49 = obj10;
                          if (obj11) {
                            let tmp50 = obj10;
                            tmp49 = obj11;
                            let keys1 = Object.keys();
                            if (keys1 !== undefined) {
                              tmp49 = obj11;
                              let tmp52 = keys1[tmp];
                              while (tmp52 !== undefined) {
                                let tmp81 = tmp52;
                                if (!obj10.hasOwnProperty(tmp52)) {
                                  continue;
                                } else {
                                  let tmp53 = obj10[tmp52];
                                  let tmp54 = tmp53;
                                  if (obj11.hasOwnProperty(tmp52)) {
                                    let tmp55 = obj11[tmp52];
                                    tmp54 = tmp53;
                                    if (typeof tmp53 === "object") {
                                      tmp54 = tmp53;
                                      if (typeof tmp55 === "object") {
                                        let tmp82 = closure_17;
                                        tmp54 = closure_17(tmp55, tmp53);
                                      }
                                    }
                                  }
                                  obj11[tmp52] = tmp54;
                                  continue;
                                }
                                continue;
                              }
                            }
                          }
                        }
                        tmp48 = tmp49;
                      }
                    }
                  }
                  bubblingEventTypes2[tmp47] = tmp48;
                  continue;
                }
                continue;
              }
            }
          }
        }
        viewManagerConfig.bubblingEventTypes = tmp44;
        const directEventTypes2 = viewManagerConfig.directEventTypes;
        const genericDirectEventTypes = constants.genericDirectEventTypes;
        let tmp56 = directEventTypes2;
        if (genericDirectEventTypes) {
          tmp56 = genericDirectEventTypes;
          if (directEventTypes2) {
            tmp56 = directEventTypes2;
            const keys2 = Object.keys();
            if (keys2 !== undefined) {
              tmp56 = directEventTypes2;
              while (keys2[tmp2] !== undefined) {
                let tmp83 = tmp59;
                if (!genericDirectEventTypes.hasOwnProperty(tmp59)) {
                  continue;
                } else {
                  let obj12 = genericDirectEventTypes[tmp59];
                  let tmp60 = obj12;
                  if (directEventTypes2.hasOwnProperty(tmp59)) {
                    let obj13 = directEventTypes2[tmp59];
                    tmp60 = obj12;
                    if (typeof obj12 === "object") {
                      tmp60 = obj12;
                      if (typeof obj13 === "object") {
                        let tmp61 = obj13;
                        if (obj12) {
                          tmp61 = obj12;
                          if (obj13) {
                            let tmp62 = obj12;
                            tmp61 = obj13;
                            let keys3 = Object.keys();
                            if (keys3 !== undefined) {
                              tmp61 = obj13;
                              let tmp64 = keys3[tmp];
                              while (tmp64 !== undefined) {
                                let tmp84 = tmp64;
                                if (!obj12.hasOwnProperty(tmp64)) {
                                  continue;
                                } else {
                                  let tmp65 = obj12[tmp64];
                                  let tmp66 = tmp65;
                                  if (obj13.hasOwnProperty(tmp64)) {
                                    let tmp67 = obj13[tmp64];
                                    tmp66 = tmp65;
                                    if (typeof tmp65 === "object") {
                                      tmp66 = tmp65;
                                      if (typeof tmp67 === "object") {
                                        let tmp85 = closure_17;
                                        tmp66 = closure_17(tmp67, tmp65);
                                      }
                                    }
                                  }
                                  obj13[tmp64] = tmp66;
                                  continue;
                                }
                                continue;
                              }
                            }
                          }
                        }
                        tmp60 = tmp61;
                      }
                    }
                  }
                  directEventTypes2[tmp59] = tmp60;
                  continue;
                }
                continue;
              }
            }
          }
        }
        viewManagerConfig.directEventTypes = tmp56;
      }
      return viewManagerConfig;
    }
    const obj14 = closure_16(tmp42.getDefaultEventTypes)();
    if (obj14) {
      if (viewManagerConfig) {
        for (const key10126 in obj14) {
          let tmp86 = key10126;
          if (!obj14.hasOwnProperty(key10126)) {
            continue;
          } else {
            let obj15 = obj14[key10126];
            let tmp70 = obj15;
            if (viewManagerConfig.hasOwnProperty(key10126)) {
              let obj16 = viewManagerConfig[key10126];
              tmp70 = obj15;
              if (typeof obj15 === "object") {
                tmp70 = obj15;
                if (typeof obj16 === "object") {
                  let tmp71 = obj16;
                  if (obj15) {
                    tmp71 = obj15;
                    if (obj16) {
                      let tmp72 = obj15;
                      tmp71 = obj16;
                      let keys4 = Object.keys();
                      if (keys4 !== undefined) {
                        tmp71 = obj16;
                        let tmp74 = keys4[tmp];
                        while (tmp74 !== undefined) {
                          let tmp87 = tmp74;
                          if (!obj15.hasOwnProperty(tmp74)) {
                            continue;
                          } else {
                            let tmp75 = obj15[tmp74];
                            let tmp76 = tmp75;
                            if (obj16.hasOwnProperty(tmp74)) {
                              let tmp77 = obj16[tmp74];
                              tmp76 = tmp75;
                              if (typeof tmp75 === "object") {
                                tmp76 = tmp75;
                                if (typeof tmp77 === "object") {
                                  let tmp88 = closure_17;
                                  tmp76 = closure_17(tmp77, tmp75);
                                }
                              }
                            }
                            obj16[tmp74] = tmp76;
                            continue;
                          }
                          continue;
                        }
                      }
                    }
                  }
                  tmp70 = tmp71;
                }
              }
            }
            viewManagerConfig[key10126] = tmp70;
            continue;
          }
          continue;
        }
      }
    }
  }

}
  closure_1 = require(67).default;
  closure_2 = require(79).default;
  closure_3 = require(69).default;
  closure_4 = require(70).default;
  closure_5 = require(71).default;
  closure_6 = require(72).default;
  closure_7 = require(62).default;
  closure_8 = require(93).default;
  closure_9 = require(73).default;
  closure_10 = require(75).default;
  closure_11 = require(94).default;
  closure_12 = require(95).default;
  closure_13 = require(96).default;
  closure_14 = require(78).default;
  closure_15 = require(97).default;
  closure_16 = require(99);
  closure_18 = getNativeComponentAttributes;
}
