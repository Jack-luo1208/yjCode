function se(arg0, arg1, arg2) {
  if (arg0.slice) {
    return arg0.slice(arg1, arg2);
  } else {
    const diff = arg2 - arg1;
    const _ArrayBuffer = ArrayBuffer;
    const self = this;
    const self2 = this;
    const arrayBuffer = new ArrayBuffer(diff);
    const _Uint8Array = Uint8Array;
    const self3 = this;
    const self4 = this;
    const uint8Array = new Uint8Array(arrayBuffer);
    const _Uint8Array2 = Uint8Array;
    const self5 = this;
    const self6 = this;
    const set = uint8Array.set;
    const uint8Array1 = new Uint8Array(arg0, arg1, diff);
    const result = set(uint8Array1, 0);
    return arrayBuffer;
  }
}
