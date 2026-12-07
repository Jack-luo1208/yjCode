function parseLength(arg0) {
  const match = closure_1_3.exec(arg0);
  if (match) {
    const _parseFloat = parseFloat;
    const parsed = parseFloat(match[1]);
    if (match[2] > null) {
      if (parsed < 0) {
        return null;
      }
    }
    return parsed;
  } else {
    return null;
  }
}
