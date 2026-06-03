#! /usr/bin/gawk -f
# pre.awk

/^[^;]/{                            # 1
    gsub(/^@/, "~@", $0);           # 2
    gsub(/( *):( *)/, ":", $0);     # 3
    print;                          # 4
}
