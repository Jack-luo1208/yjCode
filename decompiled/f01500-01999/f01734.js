function parsePlatformColorArgs(arg0) {
  let num;
  let fallback = null;
  if (arg0[arg0.length - 1] != null) {
    fallback = null;
    if (typeof arg0[arg0.length - 1] === "object") {
      fallback = null;
      if (typeof arg0[arg0.length - 1].fallback === "string") {
        fallback = tmp.fallback;
      }
    }
  }
  if (fallback > null) {
    let length = arg0.length;
  } else {
    length = arg0.length - 1;
  }
  const items = [];
  for (let num = 0; num < length; num = num + 1) {
    let tmp3 = arg0[num];
    let tmp4 = num;
    if (typeof tmp3 === "string") {
      let arr1 = items.push(tmp3);
    }
  }
  return { names: items, fallback };
}
