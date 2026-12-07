module.exports = function f187(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let num;
  exports.byteLength = function byteLength() { /* body not rendered: F2722 */ };
  exports.toByteArray = function toByteArray() {
  var arg0;

  let tmp2;
  let tmp3;
  if (0 < arg0.length % 4) {
    const _Error = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("Invalid string. Length must be a multiple of 4");
    throw error;
  } else {
    let index = arg0.indexOf("=");
    if (index >= -1) {
      index = length;
    }
    let num = 0;
    if (index < arg0.length) {
      num = 4 - index % 4;
    }
    const items = [, ];
    items[0] = index;
    items[1] = num;
    [tmp2, tmp3] = items;
    const self = this;
    const self2 = this;
    const tmp5 = new closure_2((tmp2 + tmp3) * 3 / 4 - tmp3);
    let diff = tmp2;
    if (tmp3 > 0) {
      diff = tmp2 - 4;
    }
    let num11 = 0;
    let num12 = 0;
    let num13 = 0;
    let num14 = 0;
    if (0 < diff) {
      do {
        let tmp8 = closure_1;
        let tmp9 = closure_1[arg0.charCodeAt(arg0, num11)] << 18;
        let tmp10 = closure_1[arg0.charCodeAt(arg0, num11 + 1)] << 12;
        let tmp11 = closure_1[arg0.charCodeAt(arg0, num11 + 2)] << 6;
        let tmp12 = tmp9 | tmp10 | tmp11 | closure_1[arg0.charCodeAt(arg0, num11 + 3)];
        let sum = num12 + 1;
        tmp5[num12] = tmp12 >> 16 & 255;
        let sum1 = sum + 1;
        tmp5[sum] = tmp12 >> 8 & 255;
        num12 = sum1 + 1;
        tmp5[sum1] = tmp12 & 255;
        num11 = num11 + 4;
        num14 = num12;
        num13 = num11;
      } while (num11 < diff);
    }
    let sum2 = num14;
    if (tmp3 >= 2) {
      sum2 = num14 + 1;
      const tmp17 = closure_1[arg0.charCodeAt(arg0, num13)] << 2;
      tmp5[num14] = (tmp17 | closure_1[arg0.charCodeAt(arg0, num13 + 1)] >> 4) & 255;
    }
    if (tmp3 >= 1) {
      const tmp19 = closure_1[arg0.charCodeAt(arg0, num13)] << 10;
      const tmp20 = closure_1[arg0.charCodeAt(arg0, num13 + 1)] << 4;
      const tmp21 = tmp19 | tmp20 | closure_1[arg0.charCodeAt(arg0, num13 + 2)] >> 2;
      tmp5[sum2] = tmp21 >> 8 & 255;
      tmp5[sum2 + 1] = tmp21 & 255;
    }
    return tmp5;
  }

};
  exports.fromByteArray = function fromByteArray() {
  var arg0;

  let sum;
  const result = length % 3;
  const items = [];
  const diff = length - result;
  let num = 0;
  if (0 < diff) {
    do {
      sum = num + 16383;
      let sum2 = num;
      let tmp5 = sum;
      let push = items.push;
      if (diff < sum) {
        tmp5 = diff;
      }
      let items1 = [];
      if (sum2 < tmp5) {
        do {
          let sum1 = (arg0[sum2] << 16 & 16711680) + (arg0[sum2 + 1] << 8 & 65280) + (arg0[sum2 + 2] & 255);
          let tmp7 = closure_0;
          let arr1 = items1.push(closure_0[sum1 >> 18 & 63] + closure_0[sum1 >> 12 & 63] + closure_0[sum1 >> 6 & 63] + closure_0[sum1 & 63]);
          sum2 = sum2 + 3;
        } while (sum2 < tmp5);
      }
      let arr3 = push(items1.join(""));
      num = sum;
    } while (sum < diff);
  }
  if (result >= 1) {
    items.push(`${closure_0[arg0[arg0.length - 1] >> 2]}${closure_0[arg0[arg0.length - 1] << 4 & 63]}==`);
  } else if (result >= 2) {
    const sum3 = (arg0[length - 2] << 8) + arg0[length - 1];
    items.push(`${closure_0[tmp13 >> 10]}${closure_0[tmp13 >> 4 & 63]}${closure_0[tmp13 << 2 & 63]}=`);
  }
  return items.join("");

};
  const items = [];
  closure_0 = items;
  const items1 = [];
  closure_1 = items1;
  closure_2 = typeof Uint8Array !== "undefined" ? Uint8Array : Array;
  for (let num = 0; num < "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".length; num = num + 1) {
    items[num] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"[num];
    let charCodeAt = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charCodeAt;
    items1["ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charCodeAt(num)] = num;
  }
  items1["-".charCodeAt(0)] = 62;
  items1["_".charCodeAt(0)] = 63;
}
