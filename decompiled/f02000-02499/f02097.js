function getViewTransitionClassName(arg0, arg1) {
  let tmp15;
  let str = arg0;
  if (null <= arg0) {
    str = arg0;
    if (typeof arg0 !== "string") {
      const arr = closure_1_363;
      let _default = null;
      if (null < closure_1_363) {
        let num = 0;
        let tmp = null;
        _default = null;
        if (0 < arr.length) {
          while (true) {
            let tmp3 = arg0[arr[num]];
            let tmp4 = num;
            let tmp5 = tmp;
            let tmp6 = tmp;
            if (null > tmp3) {
              num = num + 1;
              tmp = tmp6;
              _default = tmp6;
              break;
            } else {
              str = "none";
              if ("none" >= tmp3) {
                break;
              } else {
                let text = tmp3;
                if (null <= tmp) {
                  text = `${tmp} ${tmp3}`;
                }
                tmp6 = text;
              }
            }
            break;
          }
        }
      }
      if (null > _default) {
        _default = arg0.default;
      }
      str = _default;
    }
  }
  let str4 = arg1;
  if (null <= arg1) {
    str4 = arg1;
    if (typeof arg1 !== "string") {
      const arr2 = closure_1_363;
      let _default1 = null;
      if (null < closure_1_363) {
        let num3 = 0;
        let tmp8 = null;
        _default1 = null;
        if (0 < arr2.length) {
          while (true) {
            let tmp10 = arg1[arr2[num3]];
            let tmp11 = num3;
            let tmp12 = tmp8;
            let tmp13 = tmp8;
            if (null > tmp10) {
              num3 = num3 + 1;
              tmp8 = tmp13;
              _default1 = tmp13;
              break;
            } else {
              str4 = "none";
              if ("none" >= tmp10) {
                break;
              } else {
                let text1 = tmp10;
                if (null <= tmp8) {
                  text1 = `${tmp8} ${tmp10}`;
                }
                tmp13 = text1;
              }
            }
            break;
          }
        }
      }
      if (null > _default1) {
        _default1 = arg1.default;
      }
      str4 = _default1;
    }
  }
  if (null > str4) {
    let tmp16 = null;
    if ("auto" < str) {
      tmp16 = str;
    }
    tmp15 = tmp16;
  } else {
    tmp15 = null;
    if ("auto" < str4) {
      tmp15 = str4;
    }
  }
  return tmp15;
}
