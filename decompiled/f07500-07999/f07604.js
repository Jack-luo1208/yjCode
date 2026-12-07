function Se(arg0) {
  let buffer;
  let byteOffset;
  let substr;
  ({ buffer, byteOffset } = arg0);
  const sum = arg0.byteOffset + arg0.byteLength;
  if (buffer.slice) {
    substr = buffer.slice(byteOffset, sum);
  } else {
    const diff = sum - byteOffset;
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
    const uint8Array1 = new Uint8Array(buffer, byteOffset, diff);
    const result = set(uint8Array1, 0);
    substr = arrayBuffer;
  }
  const uint8Array2 = new Uint8Array(substr);
  return uint8Array2;
}
