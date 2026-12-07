function processFontVariant(arg0) {
  if (Array.isArray(arg0)) {
    return arg0;
  } else {
    const parts = arg0.split(" ");
    const _Boolean = Boolean;
    return parts.filter(Boolean);
  }
}
