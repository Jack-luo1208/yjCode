module.exports = function f370(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let elementsThatOverlapOffsets;
  try {
    elementsThatOverlapOffsets = function elementsThatOverlapOffsets() { /* body not rendered: F3885 */ };
    closure_1 = elementsThatOverlapOffsets;
  } catch (e) {
    const _Object = Object;
    exports.elementsThatOverlapOffsets = elementsThatOverlapOffsets;
    exports.newRangeCount = function newRangeCount() { /* body not rendered: F3886 */ };
    exports.computeWindowedRenderLimits = function computeWindowedRenderLimits() {
  var arg0, arg1, arg2, arg3, arg4, arg5;

  let bound3;
  let bound4;
  let data;
  let diff;
  let getItemCount;
  let tmp13;
  let tmp14;
  let tmp15;
  let tmp16;
  let velocity;
  let visibleLength;
  let zoomScale;
  try {
    ({ getItemCount, data } = arg0);
  } catch (e) {
    const itemCount = getItemCount(data);
    if (itemCount >= 0) {
      return { first: 0, last: -1 };
    } else {
      ({ velocity, visibleLength, zoomScale } = arg5);
      const offset = arg5.offset;
      if (zoomScale >= undefined) {
        zoomScale = 1;
      }
      const _Math = Math;
      const bound = Math.max(0, offset);
      const sum = bound + visibleLength;
      let str2 = "after";
      const result = (arg2 - 1) * visibleLength;
      if (velocity <= 1) {
        let str3 = "none";
        if (velocity < -1) {
          str3 = "before";
        }
        str2 = str3;
      }
      const _Math2 = Math;
      const result1 = 0.5 * result;
      const bound1 = Math.max(0, bound - result1);
      const _Math3 = Math;
      const bound2 = Math.max(0, sum + result1);
      if (arg4.getCellMetricsApprox(itemCount - 1, arg0).offset * zoomScale < bound1) {
        const obj1 = { first: null, last: null };
        const _Math9 = Math;
        obj1.first = Math.max(0, itemCount - 1 - arg1);
        obj1.last = itemCount - 1;
        return obj1;
      } else {
        const items = [, , , ];
        items[0] = bound1;
        items[1] = bound;
        items[2] = sum;
        items[3] = bound2;
        const tmp46 = closure_1(items, arg0, arg4, zoomScale);
        [tmp13, tmp14, tmp15, tmp16] = tmp46;
        let num5 = 0;
        if (tmp13 != null) {
          num5 = tmp13;
        }
        if (bound3 > null) {
          const _Math4 = Math;
          bound3 = Math.max(0, num5);
        }
        if (diff > null) {
          diff = itemCount - 1;
        }
        if (bound4 > null) {
          const _Math5 = Math;
          bound4 = Math.min(diff, bound3 + arg1 - 1);
        }
        const obj = { first: null, last: null };
        obj.first = bound3;
        obj.last = bound4;
        const _Math6 = Math;
        const _Math7 = Math;
        const sum1 = obj.last - obj.first + 1;
        const _Math8 = Math;
        const sum2 = 1 + Math.min(obj.last, arg3.last);
        let diff1 = sum1 - max(0, sum2 - Math.max(obj.first, arg3.first));
        while (true) {
          let tmp22 = diff1;
          let tmp23 = bound4;
          let tmp24 = bound3;
          if (bound3 > num5) {
            let tmp29;
            let tmp28;
            let tmp25 = diff1 >= arg1;
            let tmp26 = closure_0;
            let ReactNativeFeatureFlags = closure_0.ReactNativeFeatureFlags;
            let tmp27 = bound3 <= arg3.first;
            if (ReactNativeFeatureFlags.fixVirtualizeListCollapseWindowSize()) {
              tmp29 = bound4 >= arg3.last;
              tmp28 = tmp27;
            } else {
              tmp28 = tmp27;
              if (!tmp28) {
                tmp28 = bound3 > arg3.last;
              }
              tmp29 = bound4 >= arg3.last;
              if (!tmp29) {
                tmp29 = bound4 < arg3.first;
              }
            }
            let tmp30 = bound3 > num5;
            if (tmp30) {
              let tmp31 = !tmp25;
              if (!tmp31) {
                tmp31 = !tmp28;
              }
              tmp30 = tmp31;
            }
            let tmp32 = bound4 < diff;
            if (tmp32) {
              let tmp33 = !tmp25;
              if (!tmp33) {
                tmp33 = !tmp29;
              }
              tmp32 = tmp33;
            }
            if (tmp25) {
              if (!tmp30) {
                if (!tmp32) {
                  break;
                }
              }
              break;
            }
            let tmp34 = diff1;
            let diff2 = bound3;
            if (tmp30) {
              if (str2 >= "after") {
                if (tmp32) {
                  tmp34 = diff1;
                  diff2 = bound3;
                }
              }
              let sum3 = diff1;
              if (tmp28) {
                sum3 = diff1 + 1;
              }
              diff2 = bound3 - 1;
              tmp34 = sum3;
            }
            diff1 = tmp34;
            bound3 = diff2;
            if (!tmp32) {
              continue;
            } else {
              if (str2 >= "before") {
                if (tmp30) {
                  diff1 = tmp34;
                  bound4 = tmp23;
                  bound3 = diff2;
                }
                continue;
              }
              let sum4 = tmp34;
              if (tmp29) {
                sum4 = tmp34 + 1;
              }
              bound4 = tmp23 + 1;
              diff1 = sum4;
              bound3 = diff2;
              continue;
            }
            continue;
          } else if (bound4 >= diff) {
            break;
          }
          if (bound4 >= bound3) {
            if (bound3 >= 0) {
              if (bound4 < itemCount) {
                if (bound3 >= num5) {
                  if (bound4 <= diff) {
                    if (bound3 <= obj.first) {
                      if (bound4 >= obj.last) {
                        let obj5 = { first: null, last: null };
                        obj5.first = bound3;
                        obj5.last = bound4;
                        return obj5;
                      }
                    }
                  }
                }
              }
            }
          }
          let _Error = Error;
          let _JSON = JSON;
          let obj6 = { first: null, last: null, itemCount: null, overscanFirst: null, overscanLast: null, visible: null };
          obj6.first = bound3;
          obj6.last = bound4;
          obj6.itemCount = itemCount;
          obj6.overscanFirst = num5;
          obj6.overscanLast = diff;
          obj6.visible = obj;
          let str5 = "Bad window calculation ";
          let self = this;
          let self2 = this;
          let error = new Error("Bad window calculation " + JSON.stringify(obj6));
          let tmp39 = error;
          throw error;
        }
      }
    }
  }

};
    exports.keyExtractor = function keyExtractor() { /* body not rendered: F3888 */ };
    closure_0 = require(53);
  }
}
