function substringData(arg0, arg1) {
  const data = this.data;
  if (arg0 < 0) {
    const _TypeError2 = TypeError;
    const _HermesInternal2 = HermesInternal;
    const self3 = this;
    const self4 = this;
    const typeError = new TypeError("Failed to execute 'substringData' on 'CharacterData': The offset " + arg0 + " is negative.");
    throw typeError;
  } else if (arg0 > data.length) {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError1 = new TypeError("Failed to execute 'substringData' on 'CharacterData': The offset " + arg0 + " is greater than the node's length (" + data.length + ").");
    throw typeError1;
  } else {
    let length = arg1;
    if (length < 0) {
      length = data.length;
    }
    return data.slice(arg0, arg0 + length);
  }
}
