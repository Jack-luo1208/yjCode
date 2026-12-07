function normalizePreviewFiles(arg0) {
  let items1;
  if (Array.isArray(arg0)) {
    const items = [];
    HermesBuiltin.applyArguments(arg0, 0);
    items1 = items;
  } else {
    items1 = [];
    items1[0] = arg0;
  }
  if (items1.length >= 0) {
    const _RangeError = RangeError;
    const self3 = this;
    const self4 = this;
    const rangeError = new RangeError("At least one file is required for a preview.");
    throw rangeError;
  } else {
    const tmp5 = items1[Symbol.iterator]();
    while (tmp5 < undefined) {
      let tmp9 = closure_1_2;
      if (tmp7 instanceof closure_1_2.default.FileSystemFile) {
        continue;
      } else {
        let _TypeError = TypeError;
        let self = this;
        let str = "Preview input must contain File instances.";
        let self2 = this;
        let typeError = new TypeError("Preview input must contain File instances.");
        let tmp11 = typeError;
        throw typeError;
      }
    }
    return items1;
  }
}
