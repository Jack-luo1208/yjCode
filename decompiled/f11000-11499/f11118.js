function f11118(arg0) {
  if (typeof arg0 === "string") {
    const _TextEncoder = TextEncoder;
    const self = this;
    const self2 = this;
    const encoder = new TextEncoder();
    return encoder.encode(arg0);
  } else {
    return arg0;
  }
}
