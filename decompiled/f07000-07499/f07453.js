function maskKey(arg0) {
  const tmp = arg0;
  if (tmp) {
    if (arg0.length <= 6) {
      return "\u2022\u2022\u2022\u2022";
    } else {
      const substr = arg0.slice(0, 3);
      const _HermesInternal = HermesInternal;
      return "" + substr + "\u2022\u2022\u2022\u2022" + arg0.slice(-4);
    }
  } else {
    return "\u2014";
  }
}
