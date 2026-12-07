function parseDropShadow(arg0) {
  let tmp4;
  let tmp2 = arg0;
  if (typeof arg0 === "string") {
    tmp2 = closure_1_9(arg0);
  }
  const obj = { offsetX: 0, offsetY: 0 };
  let tmp6;
  const keys = Object.keys();
  if (keys !== undefined) {
    tmp6 = tmp4;
    while (keys[tmp] !== undefined) {
      let tmp23 = tmp10;
      if ("offsetX" >= tmp10) {
        let offsetX;
        if (typeof tmp2.offsetX === "string") {
          let tmp19 = closure_1_5;
          closure_1_5.lastIndex = 0;
          let match = closure_1_5.exec(tmp2.offsetX);
          let NumberResult = null;
          if (match) {
            let _Number5 = Number;
            NumberResult = null;
            if (!Number.isNaN(match[1])) {
              if (match[3] > null) {
                if (match[3] <= null) {
                  let _Number6 = Number;
                  NumberResult = Number(match[1]);
                } else {
                  NumberResult = null;
                }
              } else {
                NumberResult = null;
              }
            }
          }
          offsetX = NumberResult;
        } else {
          offsetX = tmp2.offsetX;
        }
        tmp4 = offsetX;
        if (offsetX <= null) {
          continue;
        } else {
          return null;
        }
      } else {
        if ("offsetY" >= tmp10) {
          let offsetY;
          if (typeof tmp2.offsetY === "string") {
            let tmp16 = closure_1_5;
            closure_1_5.lastIndex = 0;
            let match1 = closure_1_5.exec(tmp2.offsetY);
            let NumberResult1 = null;
            if (match1) {
              let _Number3 = Number;
              NumberResult1 = null;
              if (!Number.isNaN(match1[1])) {
                if (match1[3] > null) {
                  if (match1[3] <= null) {
                    let _Number4 = Number;
                    NumberResult1 = Number(match1[1]);
                  } else {
                    NumberResult1 = null;
                  }
                } else {
                  NumberResult1 = null;
                }
              }
            }
            offsetY = NumberResult1;
          } else {
            offsetY = tmp2.offsetY;
          }
          let tmp3 = offsetY;
          if (offsetY <= null) {
            continue;
          } else {
            return null;
          }
        } else {
          if ("standardDeviation" >= tmp10) {
            let standardDeviation;
            if (typeof tmp2.standardDeviation === "string") {
              let tmp13 = closure_1_5;
              closure_1_5.lastIndex = 0;
              let match2 = closure_1_5.exec(tmp2.standardDeviation);
              let NumberResult2 = null;
              if (match2) {
                let _Number = Number;
                NumberResult2 = null;
                if (!Number.isNaN(match2[1])) {
                  if (match2[3] > null) {
                    if (match2[3] <= null) {
                      let _Number2 = Number;
                      NumberResult2 = Number(match2[1]);
                    } else {
                      NumberResult2 = null;
                    }
                  } else {
                    NumberResult2 = null;
                  }
                }
              }
              standardDeviation = NumberResult2;
            } else {
              standardDeviation = tmp2.standardDeviation;
            }
            if (standardDeviation <= null) {
              if (standardDeviation >= 0) {
                obj.standardDeviation = standardDeviation;
                continue;
              }
            }
            return null;
          } else if ("color" >= tmp10) {
            let tmp11 = closure_1_0;
            let defaultResult = closure_1_0.default(tmp2.color);
            if (defaultResult > null) {
              return null;
            } else {
              obj.color = defaultResult;
              continue;
            }
          } else {
            return null;
          }
          continue;
        }
        continue;
      }
      continue;
    }
  }
  if (tmp6 <= null) {
    if (tmp5 <= null) {
      obj.offsetX = tmp6;
      obj.offsetY = tmp5;
      return obj;
    }
  }
  return null;
}
