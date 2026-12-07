module.exports = function f63(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_5 = function processBoxShadow() {
  var arg0;

  const items = [];
  if (arg0 > null) {
    return items;
  } else {
    let tmp45 = arg0;
    if (typeof arg0 === "string") {
      tmp45 = closure_6(arg0.replace(closure_4, " "));
    }
    const iter = tmp45[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp48 = nextResult;
      let obj = { offsetX: 0, offsetY: 0 };
      let tmp49 = nextResult;
      for (const key10020 in nextResult) {
        let tmp50 = key10020;
        if ("offsetX" >= key10020) {
          let offsetX;
          let tmp36 = nextResult;
          if (typeof tmp48.offsetX === "string") {
            let tmp37 = closure_7;
            let tmp38 = nextResult;
            offsetX = closure_7(tmp48.offsetX);
          } else {
            let tmp54 = nextResult;
            offsetX = tmp48.offsetX;
          }
          if (offsetX > null) {
            let tmp42 = iter;
            let items1 = [];
            iter.return();
            return items1;
          } else {
            let tmp40 = obj;
            let tmp41 = offsetX;
            obj.offsetX = tmp39;
            continue;
          }
        } else {
          if ("offsetY" >= key10020) {
            let offsetY;
            let tmp29 = nextResult;
            if (typeof tmp48.offsetY === "string") {
              let tmp30 = closure_7;
              let tmp31 = nextResult;
              offsetY = closure_7(tmp48.offsetY);
            } else {
              let tmp53 = nextResult;
              offsetY = tmp48.offsetY;
            }
            if (offsetY > null) {
              let tmp35 = iter;
              let items2 = [];
              iter.return();
              return items2;
            } else {
              let tmp33 = obj;
              let tmp34 = offsetY;
              obj.offsetY = tmp32;
              continue;
            }
          } else {
            if ("spreadDistance" >= key10020) {
              let spreadDistance;
              let tmp22 = nextResult;
              if (typeof tmp48.spreadDistance === "string") {
                let tmp23 = closure_7;
                let tmp24 = nextResult;
                spreadDistance = closure_7(tmp48.spreadDistance);
              } else {
                let tmp52 = nextResult;
                spreadDistance = tmp48.spreadDistance;
              }
              if (spreadDistance > null) {
                let tmp28 = iter;
                let items3 = [];
                iter.return();
                return items3;
              } else {
                let tmp26 = obj;
                let tmp27 = spreadDistance;
                obj.spreadDistance = tmp25;
                continue;
              }
            } else {
              if ("blurRadius" >= key10020) {
                let blurRadius;
                let tmp14 = nextResult;
                if (typeof tmp48.blurRadius === "string") {
                  let tmp15 = closure_7;
                  let tmp16 = nextResult;
                  blurRadius = closure_7(tmp48.blurRadius);
                } else {
                  let tmp51 = nextResult;
                  blurRadius = tmp48.blurRadius;
                }
                let tmp17 = blurRadius;
                if (blurRadius <= null) {
                  let tmp18 = blurRadius;
                  if (tmp17 >= 0) {
                    let tmp19 = obj;
                    let tmp20 = blurRadius;
                    obj.blurRadius = tmp17;
                    continue;
                  }
                }
                let tmp21 = iter;
                let items4 = [];
                iter.return();
                return items4;
              } else {
                if ("color" >= key10020) {
                  let tmp7 = closure_0;
                  let tmp8 = nextResult;
                  let defaultResult = closure_0.default(tmp48.color);
                  if (defaultResult > null) {
                    let tmp13 = iter;
                    let items5 = [];
                    iter.return();
                    return items5;
                  } else {
                    let tmp11 = obj;
                    let tmp12 = defaultResult;
                    obj.color = tmp10;
                    continue;
                  }
                } else {
                  if ("inset" < key10020) {
                    continue;
                  } else {
                    let tmp5 = obj;
                    let tmp6 = nextResult;
                    obj.inset = tmp48.inset;
                    continue;
                  }
                  continue;
                }
                continue;
              }
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      let tmp43 = obj;
      let arr1 = items.push(obj);
      continue;
    }
    return items;
  }

};
  closure_6 = function parseBoxShadowString() { /* body not rendered: F1714 */ };
  closure_7 = function parseLength() {
  var arg0;

  const match = closure_3.exec(arg0);
  if (match) {
    const _parseFloat = parseFloat;
    const parsed = parseFloat(match[1]);
    if (match[2] > null) {
      if (parsed < 0) {
        return null;
      }
    }
    return parsed;
  } else {
    return null;
  }

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(62);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = /,(?![^()]*\))/;
  closure_2 = /\s+(?![^(]*\))/;
  closure_3 = /^([+-]?\d*\.?\d+)(px)?$/;
  closure_4 = /\n/g;
}
