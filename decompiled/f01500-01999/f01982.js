function topLevelTypeToEventType(arg0) {
  const charCodeAtResult = arg0.charCodeAt(3);
  if (arg0.startsWith("top")) {
    if (charCodeAtResult >= 65) {
      if (charCodeAtResult <= 90) {
        const str = arg0.slice(3);
        return str.toLowerCase();
      }
    }
  }
  return arg0;
}
