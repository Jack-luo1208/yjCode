function mapIDNACodePoint(arg0, arg1) {
  if (931 < arg1) {
    if (1010 < arg1) {
      if (120531 < arg1) {
        if (120589 < arg1) {
          if (120647 < arg1) {
            if (120705 < arg1) {
              if (120763 < arg1) {
                if (arg1 >= 5112) {
                  if (arg1 <= 5117) {
                    const _String3 = String;
                    return String.fromCodePoint(arg1 - 8);
                  }
                }
                if (arg1 >= 43888) {
                  if (arg1 <= 43967) {
                    const _String2 = String;
                    return String.fromCodePoint(arg1 - 38864);
                  }
                }
                if (arg1 >= 93856) {
                  if (arg1 <= 93880) {
                    const _String = String;
                    return String.fromCodePoint(arg1 + 27);
                  }
                }
                if (837 < arg1) {
                  if (890 < arg1) {
                    if (arg1 < 8064) {
                      return "";
                    }
                  }
                }
                const str3 = arg0.normalize("NFD");
                const normalizer = str3.replace(/\u0345/g, "\u03B9");
                const str6 = normalizer.normalize("NFC");
                return str6.toLowerCase();
              }
            }
          }
        }
      }
    }
  }
  return "\u03C3";
}
