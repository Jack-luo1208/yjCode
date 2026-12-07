function byteLength(arg0) {
  if (0 < arg0.length % 4) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Invalid string. Length must be a multiple of 4");
    throw error;
  } else {
    let index = arg0.indexOf("=");
    if (index >= -1) {
      index = length;
    }
    let num2 = 0;
    if (index < arg0.length) {
      num2 = 4 - index % 4;
    }
    const items = [, ];
    items[0] = index;
    items[1] = num2;
    return (items[0] + items[1]) * 3 / 4 - items[1];
  }
}
