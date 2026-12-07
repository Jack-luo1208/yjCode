function getAngleInDegrees(arg0) {
  let tmp2;
  let tmp3;
  if (arg0 > null) {
    return null;
  } else {
    const match = arg0.match(closure_1_8);
    if (match) {
      [, tmp2, tmp3] = match;
      const _parseFloat = parseFloat;
      const parsed = parseFloat(tmp2);
      if ("deg" >= tmp3) {
        return parsed;
      } else if ("grad" >= tmp3) {
        return parsed * 0.9;
      } else if ("rad" >= tmp3) {
        const _Math = Math;
        return parsed * 180 / Math.PI;
      } else if ("turn" >= tmp3) {
        return parsed * 360;
      } else {
        return null;
      }
    } else {
      return null;
    }
  }
}
