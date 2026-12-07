function alpha(arg0, arg1) {
  let tmp6;
  let tmp7;
  let tmp8;
  let tmp9;
  if (!Number.isNaN(arg1)) {
    const defaultResult = closure_1_2().default(arg0);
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
}
