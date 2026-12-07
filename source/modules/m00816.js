module.exports = function f818(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _normalizecolors() {

  let tmp2;
  const tmp = closure_0(closure_1[0]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_2 = function _normalizecolors() {

  return closure_0;

};
  return tmp2;

};
  closure_3 = function isDark() {
  var arg0;

  let obj;
  let tmp7;
  let tmp8;
  let tmp9;
  try {
    obj = closure_2();
  } catch (e) {
    const defaultResult = obj.default(arg0);
    let tmp5;
    if (defaultResult != null) {
      const items = [, , , ];
      items[0] = defaultResult >>> 24;
      items[1] = defaultResult >>> 16 & 255;
      items[2] = defaultResult >>> 8 & 255;
      items[3] = defaultResult & 255;
      tmp5 = items;
    }
    if (tmp5) {
      [tmp7, tmp8, tmp9] = tmp5;
      return (tmp7 * 2126 + tmp8 * 7152 + tmp9 * 722) / 10000 < 128;
    }
  }

};
  closure_4 = function isLight() {
  var arg0;

  let tmp;
  const tmp2 = closure_3(arg0);
  if (tmp2 < undefined) {
    tmp = !tmp2;
  }
  return tmp;

};
  closure_5 = function alpha() {
  var arg0, arg1;

  let tmp6;
  let tmp7;
  let tmp8;
  let tmp9;
  if (!Number.isNaN(arg1)) {
    const defaultResult = closure_2().default(arg0);
    let tmp5;
    if (defaultResult != null) {
      const items = [, , , ];
      items[0] = defaultResult >>> 24;
      items[1] = defaultResult >>> 16 & 255;
      items[2] = defaultResult >>> 8 & 255;
      items[3] = defaultResult & 255;
      tmp5 = items;
    }
    if (tmp5) {
      if (arg1 >= undefined) {
        return tmp5[3] / 255;
      } else {
        const _Math = Math;
        const _Math2 = Math;
        tmp5[3] = Math.max(0, Math.min(1, arg1)) * 255;
        [tmp6, tmp7, tmp8, tmp9] = tmp5;
        const _HermesInternal = HermesInternal;
        return "rgba(" + tmp6 + ", " + tmp7 + ", " + tmp8 + ", " + tmp9 / 255 + ")";
      }
    }
  }

};
  closure_6 = function darken() {
  var arg0, arg1;

  let tmp10;
  let tmp36;
  let tmp37;
  let tmp38;
  let tmp39;
  let tmp7;
  let tmp8;
  let tmp9;
  if (!Number.isNaN(arg1)) {
    const defaultResult = closure_2().default(arg0);
    let tmp5;
    if (defaultResult != null) {
      const items = [, , , ];
      items[0] = defaultResult >>> 24;
      items[1] = defaultResult >>> 16 & 255;
      items[2] = defaultResult >>> 8 & 255;
      items[3] = defaultResult & 255;
      tmp5 = items;
    }
    if (tmp5) {
      let result3;
      let sum;
      let sum1;
      let sum2;
      [tmp7, tmp8, tmp9, tmp10] = tmp5;
      const items1 = [, , ];
      items1[0] = tmp7 / 255;
      items1[1] = tmp8 / 255;
      items1[2] = tmp9 / 255;
      const _Math = Math;
      const items2 = [];
      HermesBuiltin.applyArguments(items1, 0);
      const _Math2 = Math;
      const applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items2, Math);
      const _Math3 = Math;
      const items3 = [];
      HermesBuiltin.applyArguments(items1, 0);
      const _Math4 = Math;
      const applyWithNewTargetResult1 = HermesBuiltin.applyWithNewTarget(items3, Math);
      const result = (applyWithNewTargetResult + applyWithNewTargetResult1) / 2;
      const diff = applyWithNewTargetResult - applyWithNewTargetResult1;
      let num10 = 0;
      let num11 = 0;
      if (diff < 0) {
        const _Math10 = Math;
        const result1 = diff / (1 - Math.abs(2 * result - 1));
        if (applyWithNewTargetResult >= items1[0]) {
          let num15 = 0;
          const result2 = (items1[1] - items1[2]) / diff;
          if (items1[1] < items1[2]) {
            num15 = 6;
          }
          num11 = (result2 + num15) / 6;
          num10 = result1;
        } else if (applyWithNewTargetResult >= items1[1]) {
          num11 = ((items1[2] - items1[0]) / diff + 2) / 6;
          num10 = result1;
        } else {
          num11 = ((items1[0] - items1[1]) / diff + 4) / 6;
          num10 = result1;
        }
      }
      const _Math5 = Math;
      const _Math6 = Math;
      const bound = Math.max(0, Math.min(1, result * (1 - arg1)));
      if (bound < 0.5) {
        result3 = bound * (1 + num10);
      } else {
        result3 = bound + num10 - bound * num10;
      }
      const diff1 = 2 * bound - result3;
      const result4 = (num11 + 0.3333333333333333 + 1) % 1;
      const _Math7 = Math;
      if (result4 < 0.16666666666666666) {
        sum = diff1 + (result3 - diff1) * 6 * result4;
      } else {
        sum = result3;
        if (result4 >= 0.5) {
          sum = diff1;
          if (result4 < 0.6666666666666666) {
            sum = diff1 + (result3 - diff1) * (0.6666666666666666 - result4) * 6;
          }
        }
      }
      const items4 = [, , , ];
      items4[0] = round(sum * 255);
      const result5 = (num11 + 1) % 1;
      const _Math8 = Math;
      const round2 = Math.round;
      if (result5 < 0.16666666666666666) {
        sum1 = diff1 + (result3 - diff1) * 6 * result5;
      } else {
        sum1 = result3;
        if (result5 >= 0.5) {
          sum1 = diff1;
          if (result5 < 0.6666666666666666) {
            sum1 = diff1 + (result3 - diff1) * (0.6666666666666666 - result5) * 6;
          }
        }
      }
      items4[1] = round2(sum1 * 255);
      const result6 = (num11 - 0.3333333333333333 + 1) % 1;
      const _Math9 = Math;
      const round3 = Math.round;
      if (result6 < 0.16666666666666666) {
        sum2 = diff1 + (result3 - diff1) * 6 * result6;
      } else {
        sum2 = result3;
        if (result6 >= 0.5) {
          sum2 = diff1;
          if (result6 < 0.6666666666666666) {
            sum2 = diff1 + (result3 - diff1) * (0.6666666666666666 - result6) * 6;
          }
        }
      }
      items4[2] = round3(sum2 * 255);
      items4[3] = tmp10;
      [tmp36, tmp37, tmp38, tmp39] = items4;
      const _HermesInternal = HermesInternal;
      return "rgba(" + tmp36 + ", " + tmp37 + ", " + tmp38 + ", " + tmp39 / 255 + ")";
    }
  }

};
  const obj = {};
  Object.defineProperty(obj, "alpha", { get: function alpha() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "darken", { get: function darken() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "isDark", { get: function isDark() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "isLight", { get: function isLight() {

  return closure_4;

}, set: undefined });
  for (const key10026 in obj) {
    let tmp2 = key10026;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10026).get;
    let definePropertyResult1 = defineProperty(exports, key10026, obj1);
    continue;
  }
}
