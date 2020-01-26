#!/usr/bin/python

import sys
import os
import random
import git 
import math


####################################################################################
## This script samples a commit pair randomly. It samples increasing order.       ##
####################################################################################

def get_all_commit_hashes(argv):
	sha = []
	with open(argv) as f:
		for line in f:
			sha.append(line)
	return sha

def sample(argv1, argv2):
	sha = get_all_commit_hashes(argv1)
	print len(sha)

	begin = 1
	ll = len(sha)
	if (ll >= 150):
		begin = int(ll / 2)

	var = random.sample(range( begin, len(sha) - 1), 70)
	var.sort()
	filename = "SAMPLED_COMMITS/" + argv2
	print sha
	with open(filename, 'w') as f:
		for i in var:
			f.write(sha[i % len(sha)])
			f.write(sha[ (i + 1) % len(sha)]) 

	
if __name__ == "__main__":
	sample(sys.argv[1], sys.argv[2])
