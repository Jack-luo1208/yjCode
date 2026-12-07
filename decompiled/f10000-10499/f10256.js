function f10256(arg0) {
  const parts = arg0.split(":");
  const str = parts.shift();
  const trimmed = str.trim();
  if (trimmed) {
    const str2 = parts.join(":");
    closure_1_0.append(trimmed, str2.trim());
  }
}
