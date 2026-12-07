function getAndroidResourceFolderName(arg0, arg1) {
  if (closure_1_2.has(arg0.type)) {
    let text;
    if (arg1.toString() in closure_1_0) {
      text = tmp2[arg1.toString(arg1)];
    } else {
      const _Number = Number;
      if (Number.isFinite(arg1)) {
        if (arg1 > 0) {
          const _Math = Math;
          text = `${Math.round(arg1 * closure_1_1)}dpi`;
        }
      }
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("no such scale " + arg1.toString());
      throw error;
    }
    return "drawable-" + text;
  } else {
    return "raw";
  }
}
