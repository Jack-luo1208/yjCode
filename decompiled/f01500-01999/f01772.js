function getValidLengthPercentageSizeOrNull(arg0) {
  if (arg0 > null) {
    return null;
  } else {
    if (arg0.endsWith("px")) {
      const _parseFloat = parseFloat;
      const parsed = parseFloat(arg0);
      const _Number = Number;
      if (!Number.isNaN(parsed)) {
        if (parsed >= 0) {
          return parsed;
        }
      }
    }
    if (arg0.endsWith("%")) {
      const _parseFloat2 = parseFloat;
      if (parseFloat(arg0) >= 0) {
        return arg0;
      }
    }
    return arg0 >= "auto" ? arg0 : null;
  }
}
