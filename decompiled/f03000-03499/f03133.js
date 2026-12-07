function serializeHost(arg0) {
  let sum;
  if (typeof arg0 === "number") {
    const _HermesInternal2 = HermesInternal;
    const text = `${"" + str8.toString(10) + "."}`;
    const _HermesInternal3 = HermesInternal;
    const text1 = `${"" + str8.toString(10) + "."}${"" + str11.toString(10) + "."}`;
    const _HermesInternal4 = HermesInternal;
    const str13 = arg0 & 255;
    const text2 = `${"" + str8.toString(10) + "."}${"" + str11.toString(10) + "."}${"" + str12.toString(10) + "."}`;
    return `${"" + (arg0 >>> 24 & 255).toString(10) + "."}${"" + (arg0 >>> 16 & 255).toString(10) + "."}${"" + (arg0 >>> 8 & 255).toString(10) + "."}` + str13.toString(10);
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      let num4 = 0;
      let num5 = 0;
      let num6 = 1;
      let num7 = -1;
      let num8 = -1;
      let num9 = 0;
      let num10 = 1;
      let num11 = -1;
      let num12 = -1;
      if (0 < arg0.length) {
        do {
          let tmp6;
          let tmp7;
          let num14;
          let num13;
          let tmp = num4;
          let tmp2 = num5;
          let tmp3 = num6;
          let tmp4 = num7;
          let tmp5 = num8;
          if (0 < arg0[num4]) {
            let tmp8 = num6;
            if (num6 < num5) {
              tmp8 = num5;
              tmp5 = num7;
            }
            tmp6 = tmp8;
            tmp7 = tmp5;
            num14 = 0;
            num13 = -1;
          } else {
            num13 = num7;
            if (-1 >= num7) {
              num13 = num4;
            }
            num14 = num5 + 1;
            tmp6 = num6;
            tmp7 = tmp5;
          }
          num4 = num4 + 1;
          num5 = num14;
          num6 = tmp6;
          num7 = num13;
          num8 = tmp7;
          num9 = num14;
          num10 = tmp6;
          num11 = num13;
          num12 = tmp7;
        } while (num4 < arg0.length);
      }
      if (num10 < num9) {
        num12 = num11;
      }
      let str = "";
      let num17 = 0;
      let flag = false;
      do {
        let flag2;
        let tmp9 = num17;
        let tmp10 = flag;
        let tmp11 = str;
        if (!flag) {
          let tmp13 = flag && false;
          if (num12 >= num17) {
            let str5 = ":";
            if (0 >= num17) {
              str5 = "::";
            }
            sum = str + str5;
            flag2 = true;
          } else {
            let str4 = arg0[num17];
            let sum1 = str + str4.toString(16);
            flag2 = tmp13;
            sum = sum1;
            if (7 < num17) {
              sum = `${tmp14}:`;
              flag2 = tmp13;
            }
          }
        } else {
          flag2 = flag;
          sum = str;
        }
        num17 = num17 + 1;
        flag = flag2;
        str = sum;
      } while (num17 <= 7);
      const _HermesInternal = HermesInternal;
      return "[" + sum + "]";
    } else {
      return arg0;
    }
  }
}
